package com.dvv.dao;

import com.dvv.model.ValidationRule;
import com.dvv.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ValidationRuleDAO {
    public List<ValidationRule> getAllValidationRules() {
        List<ValidationRule> rules = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM validation_rules")) {

            while (rs.next()) {
                rules.add(new ValidationRule(
                        rs.getInt("rule_id"),
                        rs.getString("field"),
                        rs.getString("validation_condition"),
                        rs.getString("expected_value"),
                        rs.getString("rule_type")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rules;
    }
}
