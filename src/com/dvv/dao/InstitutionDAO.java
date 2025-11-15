package com.dvv.dao;

import com.dvv.model.Institution;
import com.dvv.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InstitutionDAO {

    public List<Institution> getAllInstitutions() {
        List<Institution> institutions = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM institutions")) {

            while (rs.next()) {
                String code = rs.getString("code");
                String name = rs.getString("name");
                institutions.add(new Institution(code, name));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return institutions;
    }
}
