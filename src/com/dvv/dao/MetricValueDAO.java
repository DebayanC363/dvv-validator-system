package com.dvv.dao;

import com.dvv.model.MetricValue;
import com.dvv.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MetricValueDAO {
    public List<MetricValue> getAllMetricValues() {
        List<MetricValue> values = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM metric_values")) {

            while (rs.next()) {
                values.add(new MetricValue(
                        rs.getInt("id"),
                        rs.getString("institution_code"),
                        rs.getInt("metric_id"),
                        rs.getInt("value")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return values;
    }
}
