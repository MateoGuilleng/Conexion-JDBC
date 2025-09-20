package hospitaldb.connectivity;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

/*
DELIMITER //
CREATE PROCEDURE NumeroRecetasMayores18(
    IN p_idPaciente INT,
    OUT p_numRecetas INT
)
BEGIN
    DECLARE edad INT;
    SELECT TIMESTAMPDIFF(YEAR, fecha_nacimiento, CURDATE()) INTO edad
    FROM Paciente
    WHERE id_paciente = p_idPaciente;

    IF edad > 18 THEN
        SELECT COUNT(*) INTO p_numRecetas
        FROM Receta
        WHERE id_paciente = p_idPaciente;
    ELSE
        SET p_numRecetas = -1;
    END IF;
END //
DELIMITER ;
*/

public class ProcNumeroRecetas {
    public static int obtenerNumeroRecetas(Connection conn, int idPaciente) {
        int numeroRecetas = 0;
        String sql = "{CALL NumeroRecetasMayores18(?, ?)}";
        try (CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setInt(1, idPaciente); // Parámetro de entrada
            stmt.registerOutParameter(2, Types.INTEGER); // Parámetro de salida

            stmt.execute();

            numeroRecetas = stmt.getInt(2);
            if (numeroRecetas == -1) {
                System.out.println("El paciente es menor de edad, no se muestran datos");
                return 0;
            } else {
                System.out.println("Número de recetas para el paciente mayor de 18 años: " + numeroRecetas);
            }
        } catch (SQLException e) {
            System.out.println("Error al llamar al procedimiento almacenado: " + e.getMessage());
        }
        return numeroRecetas;
    }
}