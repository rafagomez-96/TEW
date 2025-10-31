package es.tew.persistence.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import es.tew.model.Incidencia;
import es.tew.persistence.DAO.IncidenciaDAO;
import es.tew.persistence.Utils.DBHelper;

public class IncidenciaDAOImpl implements IncidenciaDAO{

    private static final String TABLE_NAME = "INCIDENCIAS";

    @Override
    public void save(Incidencia data)
    {
        // Insert a new Comentario record into the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO " + TABLE_NAME + " (TITULO, DESCRIPCION, FECHA_CREACION, CATEGORIA, SOLICITANTE, TECNICO ) VALUES (?, ?, ?, ?, ?, ?)"
                );
            ) {
                ps.setString(1, data.getTitulo());
                ps.setString(2, data.getDescripcion());
                ps.setTimestamp(3, java.sql.Timestamp.valueOf(data.getFechaCreacion()));
                ps.setString(4, data.getCategoria());
                ps.setString(5, data.getSolicitante());
                ps.setString(6, data.getTecnico());
            
                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void update(Incidencia data)
    {
        // Update an existing Comentario record in the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE " + TABLE_NAME + " SET INCIDENCIA = ?, FECHA = ?, ESTADO_ANTERIOR = ?, ESTADO_NUEVO = ? WHERE ID = ?"
                );
            ) {
                ps.setString(1, data.getTitulo());
                ps.setString(2, data.getDescripcion());
                ps.setTimestamp(3, java.sql.Timestamp.valueOf(data.getFechaCreacion()));
                ps.setString(4, data.getCategoria());
                ps.setString(5, data.getSolicitante());
                ps.setString(6, data.getTecnico());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void delete(Incidencia data)
    {
        // Delete a Comentario record from the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM " + TABLE_NAME + " WHERE ID = ?"
                );
            ) {
                ps.setInt(1, data.getId());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public List<Incidencia> getAll()
    {
        // Retrieve all Comentario records from the database
        List<Incidencia> comentarios = DBHelper.executeQuery(con -> {
            List<Incidencia> result = new ArrayList<>();
            try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + TABLE_NAME)
            ) {
                while (rs.next()) {
                    Timestamp tmp = rs.getTimestamp("FECHA_CREACION");
                    result.add(new Incidencia(
                        rs.getInt("ID"),
                        rs.getString("TITULO"),
                        rs.getString("DESCRIPCION"),
                        tmp != null ? tmp.toLocalDateTime(): null,
                        rs.getString("CATEGORIA"),
                        rs.getString("SOLICITANTE"),
                        rs.getString("TECNICO")
                    ));
                }
            }
            return result;
        });

        // Return the list of Comentario objects
        return comentarios;
    }

    @Override
    public List<Incidencia> getAllOrderedByCreationDate()
    {
        // Retrieve all Comentario records from the database
        List<Incidencia> comentarios = DBHelper.executeQuery(con -> {
            List<Incidencia> result = new ArrayList<>();
            try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY FECHA_CREACION DESC")
            ) {
                while (rs.next()) {
                    Timestamp tmp = rs.getTimestamp("FECHA_CREACION");
                    result.add(new Incidencia(
                        rs.getInt("ID"),
                        rs.getString("TITULO"),
                        rs.getString("DESCRIPCION"),
                        tmp != null ? tmp.toLocalDateTime(): null,
                        rs.getString("CATEGORIA"),
                        rs.getString("SOLICITANTE"),
                        rs.getString("TECNICO")
                    ));
                }
            }
            return result;
        });

        // Return the list of Comentario objects
        return comentarios;
    }

    @Override
    public List<Incidencia> getByTecnicoOrderedByCreationDate(String dnitecnico) {
        List<Incidencia> incidencias = DBHelper.executeQuery(con -> {
            List<Incidencia> result = new ArrayList<>();
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE TECNICO = ? ORDER BY FECHA_CREACION DESC";

            try (
                PreparedStatement stmt = con.prepareStatement(sql)
            ) {
                stmt.setString(1, dnitecnico);

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA_CREACION");
                        result.add(new Incidencia(
                            rs.getInt("ID"),
                            rs.getString("TITULO"),
                            rs.getString("DESCRIPCION"),
                            tmp != null ? tmp.toLocalDateTime() : null,
                            rs.getString("CATEGORIA"),
                            rs.getString("SOLICITANTE"),
                            rs.getString("TECNICO")
                        ));
                    }
                }
            }

            return result;
        });

        // Return the list of Incidencia objects
        return incidencias;
    }

    @Override
    public List<Incidencia> getBySolicitanteOrderedByCreationDate(String dniesolicitante) {
        List<Incidencia> incidencias = DBHelper.executeQuery(con -> {
            List<Incidencia> result = new ArrayList<>();
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE SOLICITANTE = ? ORDER BY FECHA_CREACION DESC";

            try (
                PreparedStatement stmt = con.prepareStatement(sql)
            ) {
                stmt.setString(1, dniesolicitante);

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA_CREACION");
                        result.add(new Incidencia(
                            rs.getInt("ID"),
                            rs.getString("TITULO"),
                            rs.getString("DESCRIPCION"),
                            tmp != null ? tmp.toLocalDateTime() : null,
                            rs.getString("CATEGORIA"),
                            rs.getString("SOLICITANTE"),
                            rs.getString("TECNICO")
                        ));
                    }
                }
            }

            return result;
        });

        // Return the list of Incidencia objects
        return incidencias;
    }
}
