/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitaldb.connectivity;

/**
 *
 * @author USER
 */
public class JavaDatabaseConnectivity {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        dbConnection dbc = new dbConnection();
        

        // CrearCita.crear(
        // dbc.conectar(),
        // 2, // id_cita
        // "2025-10-01 09:00:00", // fecha_hora
        // "Consulta de rutina", // motivo
        // "Pendiente", // estado
        // 1, // id_paciente
        // 1  // id_medico


        // // Leer todas las citas
        // LeerCita.leer(dbc.conectar());

        // Actualizar una cita
        // ActualizarCita.actualizar(
        //     dbc.conectar(),
        //     2, // id_cita
        //     "Confirmada", // nuevoEstado
        //     "2025-10-01 10:00:00" // nuevaFechaHora
        // );
        
        // // Eliminar una cita
        // EliminarCita.eliminar(
        //     dbc.conectar(),
        //     2 // id_cita
        // );

        // Llama al procedimiento almacenado para obtener el número de recetas
        int recetas = ProcNumeroRecetas.obtenerNumeroRecetas(dbc.conectar(), 7); // 7 es el id del paciente
        if (recetas > 0) {
            System.out.println("Recetas encontradas: " + recetas);
        }
        // Si el paciente es menor de edad, el mensaje ya se muestra desde el método
    }
    
}
