package hospitaldb.connectivity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ActualizarCita {
    public static void actualizar(Connection conn, int id_cita, String nuevoEstado, String nuevaFechaHora) {
        String sql = "UPDATE Cita SET estado = ?, fecha_hora = ? WHERE id_cita = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nuevoEstado);
            stmt.setString(2, nuevaFechaHora);
            stmt.setInt(3, id_cita);
            stmt.executeUpdate();
            System.out.println("Cita actualizada");
        } catch (SQLException e) {
            System.out.println("Error al actualizar cita: " + e.getMessage());
        }
    }
}