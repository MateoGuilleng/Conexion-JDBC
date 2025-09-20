package hospitaldb.connectivity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EliminarCita {
    public static void eliminar(Connection conn, int id_cita) {
        String sql = "DELETE FROM Cita WHERE id_cita = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_cita);
            stmt.executeUpdate();
            System.out.println("Cita eliminada");
        } catch (SQLException e) {
            System.out.println("Error al eliminar cita: " + e.getMessage());
        }
    }
}