package dao;

import java.sql.Connection;

import java.sql.PreparedStatement;

public class DevolucionDAO {

    // Método devolución
    public boolean realizarDevolucion(

            String documento){

        try {

            // Obtener conexión
            Connection cn =
                    Conexion.getConnection();

            // Actualizar material
            String sql =
                    "UPDATE material "
                    + "SET estado='Disponible' "
                    + "WHERE codigo=?";

            PreparedStatement pst =
                    cn.prepareStatement(sql);

            pst.setString(
                    1,
                    documento);

            int resultado =
                    pst.executeUpdate();

            // Validar actualización
            if(resultado > 0){

                // Actualizar préstamo
                String sqlPrestamo =
                        "UPDATE prestamos "
                        + "SET estado='DEVUELTO' "
                        + "WHERE codigo_documento=? "
                        + "AND estado='ACTIVO'";

                PreparedStatement pstPrestamo =
                        cn.prepareStatement(
                                sqlPrestamo);

                pstPrestamo.setString(
                        1,
                        documento);

                pstPrestamo.executeUpdate();

                return true;
            }

            return false;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }
}