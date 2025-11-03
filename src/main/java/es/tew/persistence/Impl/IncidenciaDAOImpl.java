package es.tew.persistence.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import es.tew.model.Incidencia;
import es.tew.persistence.DAO.IncidenciaDAO;
import es.tew.persistence.Utils.DBHelper;

public class IncidenciaDAOImpl implements IncidenciaDAO{

    private static final String TABLE_NAME = "INCIDENCIAS";

    /* ======================================================================
     *
     *     BASIC CRUD OPERATIONS
     * 
     * ====================================================================== 
    */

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
    public Optional<Incidencia> getById(Object id) {
        return DBHelper.executeQuery(con -> {
            Incidencia result = null;
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE ID = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setObject(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA_CREACION");
                        result = new Incidencia(
                            rs.getInt("ID"),
                            rs.getString("TITULO"),
                            rs.getString("DESCRIPCION"),
                            tmp != null ? tmp.toLocalDateTime(): null,
                            rs.getString("CATEGORIA"),
                            rs.getString("SOLICITANTE"),
                            rs.getString("TECNICO")
                        );
                    }
                }
            }
            return Optional.ofNullable(result);
        });
    }

    /* ======================================================================
     *
     *     OTHER OPERATIONS
     * 
     * ====================================================================== 
    */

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

    @Override
    public Map<String, Long> getNumeroIncidenciasPorEstado() {
        // Estado actual = último ESTADO_NUEVO por incidencia (registro con FECHA máxima).
        // Se cuenta cuántas incidencias hay por estado actual.
        return DBHelper.executeQuery(con -> {
            Map<String, Long> result = new LinkedHashMap<>();

            String sql =
                "SELECT h.ESTADO_NUEVO AS ESTADO, COUNT(*) AS TOTAL " +
                "FROM HISTORIALESTADOS h " +
                "JOIN ( " +
                "   SELECT INCIDENCIA, MAX(FECHA) AS FECHA " +
                "   FROM HISTORIALESTADOS " +
                "   GROUP BY INCIDENCIA " +
                ") last ON last.INCIDENCIA = h.INCIDENCIA AND last.FECHA = h.FECHA " +
                "GROUP BY h.ESTADO_NUEVO";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    String estado = rs.getString("ESTADO");
                    long total = rs.getLong("TOTAL");
                    result.put(estado, total);
                }
            }

            return result;
        });
    }

    @Override
    public Map<String, Long> getNumeroIncidenciasPorCategoria() {
        // Conteo simple por CATEGORIA en INCIDENCIAS.
        return DBHelper.executeQuery(con -> {
            Map<String, Long> result = new LinkedHashMap<>();

            String sql = "SELECT CATEGORIA, COUNT(*) AS TOTAL FROM " + TABLE_NAME + " GROUP BY CATEGORIA";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    String categoria = rs.getString("CATEGORIA");
                    long total = rs.getLong("TOTAL");
                    result.put(categoria, total);
                }
            }

            return result;
        });
    }

    @Override
    public Double getTiempoMedioResolucion() {
        // Media de (FECHA_CIERRE_PRIMERA_VEZ - FECHA_CREACION) SOLO para incidencias que han sido 'Cerrada'.
        // Se calcula en Java sobre el resultado para mantener compatibilidad ANSI/H2.
        return DBHelper.executeQuery(con -> {
            String sql =
                "SELECT i.FECHA_CREACION AS F_CREACION, c.FECHA_CIERRE AS F_CIERRE " +
                "FROM " + TABLE_NAME + " i " +
                "JOIN ( " +
                "  SELECT INCIDENCIA, MIN(FECHA) AS FECHA_CIERRE " +
                "  FROM HISTORIALESTADOS " +
                "  WHERE ESTADO_NUEVO = 'Cerrada' " +
                "  GROUP BY INCIDENCIA " +
                ") c ON c.INCIDENCIA = i.ID";

            long acumuladoMillis = 0L;
            long contador = 0L;

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    Timestamp fCreacion = rs.getTimestamp("F_CREACION");
                    Timestamp fCierre = rs.getTimestamp("F_CIERRE");
                    if (fCreacion != null && fCierre != null) {
                        long delta = fCierre.getTime() - fCreacion.getTime(); // milisegundos
                        if (delta >= 0) {
                            acumuladoMillis += delta;
                            contador++;
                        }
                    }
                }
            }

            if (contador == 0L) return null; // No hay incidencias cerradas

            // Por defecto devolvemos el promedio en segundos (Double).
            return (acumuladoMillis / 1000.0) / (double) contador;
        });
    }

    @Override
    public Incidencia getIncidenciaMasAntiguaSinResolver() {
        // Selecciona la incidencia cuyo estado actual != 'Cerrada' con menor FECHA_CREACION.
        return DBHelper.executeQuery(con -> {
            Incidencia result = null;

            String sql =
                "SELECT i.* " +
                "FROM " + TABLE_NAME + " i " +
                "JOIN ( " +
                "   SELECT h1.INCIDENCIA, h1.ESTADO_NUEVO " +
                "   FROM HISTORIALESTADOS h1 " +
                "   JOIN ( " +
                "       SELECT INCIDENCIA, MAX(FECHA) AS FECHA " +
                "       FROM HISTORIALESTADOS " +
                "       GROUP BY INCIDENCIA " +
                "   ) last ON last.INCIDENCIA = h1.INCIDENCIA AND last.FECHA = h1.FECHA " +
                ") curr ON curr.INCIDENCIA = i.ID " +
                "WHERE curr.ESTADO_NUEVO <> 'Cerrada' " +
                "ORDER BY i.FECHA_CREACION ASC " +
                "FETCH FIRST 1 ROWS ONLY"; // H2 compatible; en MySQL usar LIMIT 1; en PostgreSQL LIMIT 1.

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                if (rs.next()) {
                    Timestamp tmp = rs.getTimestamp("FECHA_CREACION");
                    result = new Incidencia(
                        rs.getInt("ID"),
                        rs.getString("TITULO"),
                        rs.getString("DESCRIPCION"),
                        tmp != null ? tmp.toLocalDateTime(): null,
                        rs.getString("CATEGORIA"),
                        rs.getString("SOLICITANTE"),
                        rs.getString("TECNICO")
                    );
                }
            }

            return result;
        });
    }
}