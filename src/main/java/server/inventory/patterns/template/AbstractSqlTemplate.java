/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server.inventory.patterns.template;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Template method for SQL operations to reduce duplicate try/catch/close code.
 */
public abstract class AbstractSqlTemplate<T> {

    protected abstract String getSql();
    protected abstract void prepareStatement(PreparedStatement ps, T dto) throws SQLException;
    protected abstract T mapResultSet(ResultSet rs) throws SQLException;

    // Example: template to execute update
    public int executeUpdate(T dto) throws SQLException {
        try (var conn = server.inventory.repository.DBConnection.getInstance().getConnection();
             var ps = conn.prepareStatement(getSql(), PreparedStatement.RETURN_GENERATED_KEYS)) {
            prepareStatement(ps, dto);
            int affected = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs != null && rs.next()) {
                    // subclasses may override to read key
                }
            }
            return affected;
        }
    }
}

