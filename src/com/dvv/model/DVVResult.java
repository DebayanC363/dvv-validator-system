package com.dvv.model;

public class DVVResult {
    private String institutionCode;
    private String field;
    private String message;

    public DVVResult(String institutionCode, String field, String message) {
        this.institutionCode = institutionCode;
        this.field = field;
        this.message = message;
    }

    public String getInstitutionCode() {
        return institutionCode;
    }

    public String getField() {
        return field;
    }

    public String getMessage() {
        return message;
    }
}
