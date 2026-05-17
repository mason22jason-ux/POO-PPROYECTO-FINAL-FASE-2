package usuarios;

// Importar conexión
import dao.Conexion;

// Librerías SQL
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {

    // Método login
    public String login(String usuario, String passwordHash) {

        String resultado = null;

        String sql =
                "SELECT r.nombre_rol, u.estado "
                + "FROM usuarios u "
                + "INNER JOIN roles r "
                + "ON u.id_rol = r.id_rol "
                + "WHERE u.username = ? "
                + "AND u.password_hash = ?";

        try {
            Connection cn = Conexion.getConnection();

            PreparedStatement pst = cn.prepareStatement(sql);

            pst.setString(1, usuario);
            pst.setString(2, passwordHash);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                int estado = rs.getInt("estado");

                if (estado == 0) {
                    resultado = "INACTIVO";
                } else {
                    resultado = rs.getString("nombre_rol");
                }
            }

            rs.close();
            pst.close();
            cn.close();

        } catch (Exception e) {
            System.out.println("Error en login: " + e.getMessage());
        }

        return resultado;
    }
}