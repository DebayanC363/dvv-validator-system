package com.dvv.dao;

import com.dvv.model.DVVResult;
import com.dvv.util.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DVVResultDAO {
    public void saveResult(DVVResult result) {
        String sql = "INSERT INTO dvv_results (institution_code, field, issue) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, result.getInstitutionCode());
            stmt.setString(2, result.getField());
            stmt.setString(3, result.getMessage());


            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
