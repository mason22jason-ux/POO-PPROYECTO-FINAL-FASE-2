package dao;

// Importa la clase de configuración
import configuracion.ConfiguracionPrestamo;

// Importa clases para conexión SQL
import java.sql.Connection;
import java.sql.PreparedStatement;

// Clase encargada de guardar configuraciones en MySQL
public class ConfiguracionDAO {

    // Método para guardar configuración
    public boolean guardarConfiguracion(
            ConfiguracionPrestamo config) {

        // Consulta SQL para insertar datos
        String sql = "INSERT INTO configuracion_prestamo "
                + "(max_prestamos, dias_prestamo, mora_diaria)"
                + " VALUES (?, ?, ?)";

        try {

            // Obtiene conexión a la base de datos
            Connection con = Conexion.getConnection();

            // Prepara la consulta SQL
            PreparedStatement ps =
                    con.prepareStatement(sql);

            // Inserta el valor máximo de préstamos
            ps.setInt(1,
                    config.getMaxPrestamos());

            // Inserta los días permitidos
            ps.setInt(2,
                    config.getDiasPrestamo());

            // Inserta el valor de la mora diaria
            ps.setDouble(3,
                    config.getMoraDiaria());

            // Ejecuta la consulta INSERT
            ps.executeUpdate();

            // Retorna verdadero si se guardó correctamente
            return true;

        } catch (Exception e) {

            // Muestra error en consola
            System.out.println(
                    "Error: " + e.getMessage());

            // Retorna falso si ocurre error
            return false;
        }
    }
}
