package com.polarisdigitech.boxdeliveryservice.delivery.services;

import com.polarisdigitech.boxdeliveryservice.box.domain.Box;
import com.polarisdigitech.boxdeliveryservice.box.domain.BoxId;
import com.polarisdigitech.boxdeliveryservice.box.domain.BoxRepository;
import com.polarisdigitech.boxdeliveryservice.delivery.domain.Coordinates;
import com.polarisdigitech.boxdeliveryservice.delivery.domainservices.FlightEstimator;
import com.polarisdigitech.boxdeliveryservice.delivery.dto.EstimateFlightCommand;
import com.polarisdigitech.boxdeliveryservice.delivery.dto.response.EstimateFlightResponse;
import com.polarisdigitech.boxdeliveryservice.delivery.usecases.EstimateFlightUseCase;
import com.polarisdigitech.boxdeliveryservice.shared.DomainError;
import com.polarisdigitech.boxdeliveryservice.shared.NotFoundError;
import com.polarisdigitech.boxdeliveryservice.shared.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EstimateFlightService implements EstimateFlightUseCase {

    private final BoxRepository boxRepository;

    @Transactional
    @Override
    public Result<EstimateFlightResponse, DomainError> execute(EstimateFlightCommand command) {

        Result<Coordinates, DomainError> locationResult = Coordinates.of(command.currentLatitude(), command.currentLongitude());
        if (locationResult.isFailure()) {
            return Result.failure(locationResult.getError());
        }
        BoxId boxId = BoxId.of(command.boxId());
        Optional<Box> optionalBox = boxRepository.findById(boxId);
        if (optionalBox.isEmpty()) {
            return Result.failure(locationResult.getError());
        }


        Result<Coordinates, DomainError> destionationResult = Coordinates.of(command.destinationLatitude(), command.destinationLongitude());
        if (destionationResult.isFailure()) {
            String message = "box with id: %s not found".formatted(command.boxId());
            return Result.failure(NotFoundError.of(message, command.boxId().toString()));
        }

        var currentLocation = locationResult.getValue();
        var destination = destionationResult.getValue();
        var boxWeightLimit = optionalBox.get().getWeightLimit().getValue();

        var distance = currentLocation.distanceToKm(destination);

        var estimatedResult = FlightEstimator.calculateEstimatedDeliveryTime(boxWeightLimit,
                Instant.now(), distance, command.speed(), command.itemTotalWeight());

        if (estimatedResult.isFailure()) {
            return Result.failure(estimatedResult.getError());
        }
        return Result.success(EstimateFlightResponse.from(estimatedResult.getValue()));
    }
}
