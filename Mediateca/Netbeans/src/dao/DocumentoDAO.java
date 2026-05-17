package dao;

import documentos.Documento;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DocumentoDAO {

    // Método guardar documento
    public boolean guardarDocumento(
            Documento doc) {

        try {

            // Obtener conexión
            Connection cn =
                    Conexion.getConnection();

            // Consulta SQL
            String sql =
                    "INSERT INTO material "
                    + "(codigo,titulo,tipo,estado) "
                    + "VALUES (?,?,?,?)";

            // PreparedStatement
            PreparedStatement pst =
                    cn.prepareStatement(sql);

            // Código automático
            String codigo =
                    "DOC"
                    + System.currentTimeMillis();

            // Insertar código
            pst.setString(
                    1,
                    codigo);

            // Insertar título
            pst.setString(
                    2,
                    doc.getTitulo());

            // Insertar tipo
            pst.setString(
                    3,
                    doc.getTipoDocumento());

            // Insertar estado
            pst.setString(
                    4,
                    doc.getEstado());

            // Ejecutar INSERT
            pst.executeUpdate();

            // Cerrar conexión
            cn.close();

            return true;

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());

            return false;
        }
    }
}
