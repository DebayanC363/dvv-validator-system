package com.dvv.service;

import org.json.JSONArray;
import org.json.JSONObject;
import com.dvv.dao.DVVResultDAO;
import com.dvv.dao.MetricValueDAO;
import com.dvv.dao.ValidationRuleDAO;
import com.dvv.model.DVVResult;
import com.dvv.model.MetricValue;
import com.dvv.model.ValidationRule;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ValidationService {

    public void runValidation() {
        MetricValueDAO metricValueDAO = new MetricValueDAO();
        ValidationRuleDAO ruleDAO = new ValidationRuleDAO();
        DVVResultDAO resultDAO = new DVVResultDAO();

        List<MetricValue> values = metricValueDAO.getAllMetricValues();
        List<ValidationRule> rules = ruleDAO.getAllValidationRules();
        JSONArray resultArray = new JSONArray();

        for (MetricValue value : values) {
            for (ValidationRule rule : rules) {
                if (rule.getField().equals("value")) {
                    String expectedValueStr = rule.getExpectedValue();

                    // Skip if expected value is null or "NULL"
                    if (expectedValueStr == null || expectedValueStr.equalsIgnoreCase("NULL")) {
                        continue;
                    }

                    int actual = value.getValue();
                    int expected;

                    try {
                        expected = Integer.parseInt(expectedValueStr);
                    } catch (NumberFormatException e) {
                        System.out.println("[!] Skipping invalid expected value: " + expectedValueStr);
                        continue;
                    }

                    boolean failed = switch (rule.getValidationCondition()) {
                        case ">" -> actual <= expected;
                        case "<" -> actual >= expected;
                        case "=" -> actual != expected;
                        case "!=" -> actual == expected;
                        default -> false;
                    };

                    if (failed) {
                        DVVResult result = new DVVResult(
                                value.getInstitutionCode(),
                                rule.getField(),
                                "Rule failed: value " + rule.getValidationCondition() + " " + expected
                        );

                        resultDAO.saveResult(result);

                        // Enhanced console logging
                        System.out.println("[✗] Failed | Inst: " + value.getInstitutionCode()
                                + " | Rule: value " + rule.getValidationCondition() + " " + expected
                                + " | Actual: " + actual);

                        // Add JSON object
                        JSONObject obj = new JSONObject();
                        obj.put("institution_code", result.getInstitutionCode());
                        obj.put("field", result.getField());
                        obj.put("message", result.getMessage());
                        resultArray.put(obj);
                    }
                }
            }
        }

        // Write validation report
        try (FileWriter file = new FileWriter("validation_report.json")) {
            file.write(resultArray.toString(2));
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
