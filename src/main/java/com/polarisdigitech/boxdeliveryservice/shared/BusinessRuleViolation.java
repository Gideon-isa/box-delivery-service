package com.polarisdigitech.boxdeliveryservice.shared;

import lombok.Getter;

public final class BusinessRuleViolation implements DomainError {
    @Getter
    private final String rule;
    private final String message;

    public BusinessRuleViolation(String rule, String message) {
        this.rule = rule;
        this.message = message;
    }

    public static BusinessRuleViolation of(String rule, String message) {
        return new BusinessRuleViolation(rule, message);
    }

    @Override
    public String code() {
        return "BUSINESS_RULE_VIOLATION";
    }

    @Override
    public String message() {
        return message;
    }

}
