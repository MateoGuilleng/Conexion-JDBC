package hospitaldb.connectivity;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class LeerCita {
    public static void leer(Connection conn) {
        String sql = "SELECT * FROM Cita";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id_cita") +
                    ", Fecha/Hora: " + rs.getString("fecha_hora") +
                    ", Motivo: " + rs.getString("motivo") +
                    ", Estado: " + rs.getString("estado") +
                    ", ID Paciente: " + rs.getInt("id_paciente") +
                    ", ID Médico: " + rs.getInt("id_medico")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al leer citas: " + e.getMessage());
        }
    }
}