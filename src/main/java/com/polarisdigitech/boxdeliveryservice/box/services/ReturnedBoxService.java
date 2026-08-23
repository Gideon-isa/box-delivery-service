package com.polarisdigitech.boxdeliveryservice.box.services;

import com.polarisdigitech.boxdeliveryservice.application.security.CurrentUser;
import com.polarisdigitech.boxdeliveryservice.box.domain.Box;
import com.polarisdigitech.boxdeliveryservice.box.domain.BoxId;
import com.polarisdigitech.boxdeliveryservice.box.domain.BoxRepository;
import com.polarisdigitech.boxdeliveryservice.box.domain.BoxState;
import com.polarisdigitech.boxdeliveryservice.box.dto.response.ReturnBoxResponse;
import com.polarisdigitech.boxdeliveryservice.box.usecases.ReturnedBoxUseCase;
import com.polarisdigitech.boxdeliveryservice.delivery.domain.DeliveryRepository;
import com.polarisdigitech.boxdeliveryservice.shared.DomainError;
import com.polarisdigitech.boxdeliveryservice.shared.NotFoundError;
import com.polarisdigitech.boxdeliveryservice.shared.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ReturnedBoxService implements ReturnedBoxUseCase {

    private final BoxRepository boxRepository;
    private final CurrentUser currentUser;
    private final DeliveryRepository deliveryRepository;

    @Transactional
    @Override
    public Result<ReturnBoxResponse, DomainError> execute(UUID boxId, UUID deliveryId) {
        BoxId customBoxId = BoxId.of(boxId);
        Optional<Box> optionalBox = boxRepository.findById(customBoxId);
        if (optionalBox.isEmpty()) {
            return Result.failure(NotFoundError.of("Delivery", customBoxId.toString()));
        }

        Optional<Double> distanceOptional = deliveryRepository.findDeliveryRemoteDistance(deliveryId);
        if (distanceOptional.isEmpty()) {
            return Result.failure(NotFoundError.of("delivery %s not found".formatted(deliveryId.toString()), deliveryId.toString()));
        }
        double deliveryDistance = distanceOptional.get();

        Box box = optionalBox.get();
        BoxState state = box.getState();
        box.updateBatteryAmountUsed(deliveryDistance);

        Result<Box, DomainError> transitionBox = box.transitionTo(BoxState.IDLE);
        if (transitionBox.isFailure()) {
            Result.failure(transitionBox.getError());
        }
        box.markModified(currentUser.getId());
        boxRepository.save(box);
        return Result.success(ReturnBoxResponse.to("Box has returned to base. State moved to IDLE "));
    }
}
