package hospitaldb.connectivity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CrearCita {
    public static void crear(Connection conn, int id_cita, String fecha_hora, String motivo, String estado, int id_paciente, int id_medico) {
        String sql = "INSERT INTO Cita (id_cita, fecha_hora, motivo, estado, id_paciente, id_medico) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_cita);
            stmt.setString(2, fecha_hora);
            stmt.setString(3, motivo);
            stmt.setString(4, estado);
            stmt.setInt(5, id_paciente);
            stmt.setInt(6, id_medico);
            stmt.executeUpdate();
            System.out.println("Cita creada");
        } catch (SQLException e) {
            System.out.println("Error al crear cita: " + e.getMessage());
        }
    }
}