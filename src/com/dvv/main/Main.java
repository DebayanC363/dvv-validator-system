package com.dvv.main;

import com.dvv.dao.InstitutionDAO;
import com.dvv.dao.MetricDAO;
import com.dvv.model.Institution;
import com.dvv.model.Metric;
import com.dvv.service.ValidationService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        InstitutionDAO institutionDAO = new InstitutionDAO();
        MetricDAO metricDAO = new MetricDAO();

        List<Institution> institutions = institutionDAO.getAllInstitutions();
        List<Metric> metrics = metricDAO.getAllMetrics();

        System.out.println("Institutions:");
        for (Institution inst : institutions) {
            System.out.println(inst.getCode() + " - " + inst.getName());
        }

        System.out.println("\nMetrics:");
        for (Metric metric : metrics) {
            System.out.println(metric.getId() + " - " + metric.getDescription());
        }

        ValidationService validationService = new ValidationService();
        validationService.runValidation();
    }
}
