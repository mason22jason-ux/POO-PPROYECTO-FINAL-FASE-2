package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PrestamoDAO {

    // Método realizar préstamo
    public boolean realizarPrestamo(

            String usuario,

            String documento)

            throws Exception {

        try {

            // Obtener conexión
            Connection cn =
                    Conexion.getConnection();

            // Verificar documento
            String sqlDoc =
                    "SELECT estado "
                    + "FROM material "
                    + "WHERE codigo=?";

            PreparedStatement pstDoc =
                    cn.prepareStatement(
                            sqlDoc);

            pstDoc.setString(
                    1,
                    documento);

            ResultSet rsDoc =
                    pstDoc.executeQuery();

            // Validar existencia documento
            if(!rsDoc.next()){

                throw new Exception(
                        "Documento no encontrado");
            }

            // Obtener estado
            String estado =
                    rsDoc.getString(
                            "estado");

            // Validar disponibilidad
            if(!estado.equalsIgnoreCase(
                    "Disponible")){

                throw new Exception(
                        "El documento no está disponible");
            }

            // VALIDAR MORA
            String sqlMora =
                    "SELECT mora "
                    + "FROM usuarios "
                    + "WHERE codigo_usuario=?";

            PreparedStatement pstMora =
                    cn.prepareStatement(
                            sqlMora);

            pstMora.setString(
                    1,
                    usuario);

            ResultSet rsMora =
                    pstMora.executeQuery();

            // Validar usuario
            if(rsMora.next()){

                double mora =
                        rsMora.getDouble(
                                "mora");

                // Validar deuda
                if(mora > 0){

                    throw new Exception(
                            "El usuario presenta mora pendiente");
                }
            }

            // VALIDAR LÍMITE PRÉSTAMOS
            String sqlPrestamos =
                    "SELECT COUNT(*) total "
                    + "FROM prestamos "
                    + "WHERE codigo_usuario=? "
                    + "AND estado='ACTIVO'";

            PreparedStatement pstPrestamos =
                    cn.prepareStatement(
                            sqlPrestamos);

            pstPrestamos.setString(
                    1,
                    usuario);

            ResultSet rsPrestamos =
                    pstPrestamos.executeQuery();

            // Validar cantidad
            if(rsPrestamos.next()){

                int total =
                        rsPrestamos.getInt(
                                "total");

                // Máximo 3 préstamos
                if(total >= 3){

                    throw new Exception(
                            "El usuario alcanzó el límite de préstamos");
                }
            }

            // Insert préstamo
            String sqlPrestamo =
                    "INSERT INTO prestamos "
                    + "(codigo_usuario,"
                    + "codigo_documento)"
                    + "VALUES (?,?)";

            PreparedStatement pstPrestamo =
                    cn.prepareStatement(
                            sqlPrestamo);

            pstPrestamo.setString(
                    1,
                    usuario);

            pstPrestamo.setString(
                    2,
                    documento);

            pstPrestamo.executeUpdate();

            // Actualizar material
            String sqlUpdate =
                    "UPDATE material "
                    + "SET estado='Prestado' "
                    + "WHERE codigo=?";

            PreparedStatement pstUpdate =
                    cn.prepareStatement(
                            sqlUpdate);

            pstUpdate.setString(
                    1,
                    documento);

            pstUpdate.executeUpdate();

            return true;

        } catch (Exception e) {

            throw e;
        }
    }
}