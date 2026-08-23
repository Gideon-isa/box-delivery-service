package com.polarisdigitech.boxdeliveryservice.exception;

import com.polarisdigitech.boxdeliveryservice.shared.BusinessRuleViolation;
import com.polarisdigitech.boxdeliveryservice.shared.DomainError;
import com.polarisdigitech.boxdeliveryservice.shared.InternalServerError;
import com.polarisdigitech.boxdeliveryservice.shared.NotFoundError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

public class ErrorResponse {

    // Private Method
    public static ResponseEntity<ProblemDetail> toErrorResponse(DomainError error) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        problemDetail.setTitle(error.code());
        problemDetail.setDetail(error.message());

        if (error instanceof BusinessRuleViolation violation) {
            problemDetail.setProperty("rule", violation.getRule());
        }
        if (error instanceof NotFoundError notFound) {
            problemDetail.setProperty("field", notFound.message());
        }
         if (error instanceof InternalServerError internalError) {
             problemDetail.setProperty("field", internalError.getField());
         }
        return ResponseEntity.badRequest().body(problemDetail);
    }
}
