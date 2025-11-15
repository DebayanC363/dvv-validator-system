package com.dvv.model;

public class MetricValue {
    private int id;
    private String institutionCode;
    private int metricId;
    private int value;

    public MetricValue(int id, String institutionCode, int metricId, int value) {
        this.id = id;
        this.institutionCode = institutionCode;
        this.metricId = metricId;
        this.value = value;
    }

    public int getId() { return id; }
    public String getInstitutionCode() { return institutionCode; }
    public int getMetricId() { return metricId; }
    public int getValue() { return value; }
}
