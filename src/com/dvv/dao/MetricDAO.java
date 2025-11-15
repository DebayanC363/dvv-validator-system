package com.dvv.dao;

import com.dvv.model.Metric;
import com.dvv.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MetricDAO {

    public List<Metric> getAllMetrics() {
        List<Metric> metrics = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM metrics")) {

            while (rs.next()) {
                String id = rs.getString("id");
                String description = rs.getString("description");
                metrics.add(new Metric(id, description));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return metrics;
    }
}
