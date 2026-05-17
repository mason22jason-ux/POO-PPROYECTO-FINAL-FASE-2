package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import documentos.Documento;

public class Consultas {

    // Método consulta documentos
    public List<Documento> Consulta(
        String filtro,
        String filtroTipo) {

        // Crear lista resultados
        List<Documento> listaResultados =
                new ArrayList<>();

        // SQL consulta
        String sql =
                "SELECT * FROM material "
                + "WHERE "
                + "(titulo LIKE ? "
                + "OR codigo LIKE ?)";

        // Validar filtro tipo
            if(!filtroTipo.equals("Todos")){

            sql += " AND tipo=?";
}

        // Conexión BD
        try (

                Connection con =
                        Conexion.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)) {

            // Comodín búsqueda
            String busqueda =
                    "%" + filtro + "%";

            // Parámetro título
            ps.setString(
                    1,
                    busqueda);
            
            // Parámetro código
            ps.setString(
                     2,
                    busqueda);

            // Validar tipo
            if(!filtroTipo.equals("Todos")){

                    ps.setString(
                            3,
                            filtroTipo);
            }

            // Ejecutar consulta
            ResultSet rs =
                    ps.executeQuery();

            // Recorrer resultados
            while (rs.next()) {

                // Obtener datos
                String titulo =
                        rs.getString(
                                "titulo");

                String tipo =
                        rs.getString(
                                "tipo");

                String codigo =
                        rs.getString(
                                "codigo");

                // Crear documento
                Documento doc =
                        new Documento(

                                titulo,

                                "Autor no asignado",

                                tipo,

                                codigo,

                                1,

                                "Editorial N/A",

                                "Disponible"
                        );

                // Agregar lista
                listaResultados.add(doc);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error consulta: "
                    + e.getMessage());
        }

        // Retornar lista
        return listaResultados;
    }
}