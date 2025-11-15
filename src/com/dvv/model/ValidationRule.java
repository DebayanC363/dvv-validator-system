package com.dvv.model;

public class ValidationRule {
    private int ruleId;
    private String field;
    private String validationCondition;
    private String expectedValue;
    private String ruleType;

    public ValidationRule(int ruleId, String field, String validationCondition, String expectedValue, String ruleType) {
        this.ruleId = ruleId;
        this.field = field;
        this.validationCondition = validationCondition;
        this.expectedValue = expectedValue;
        this.ruleType = ruleType;
    }

    public int getRuleId() { return ruleId; }
    public String getField() { return field; }
    public String getValidationCondition() { return validationCondition; }
    public String getExpectedValue() { return expectedValue; }
    public String getRuleType() { return ruleType; }
}
