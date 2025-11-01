package es.tew.persistence.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import es.tew.model.Usuario;
import es.tew.model.Usuario.Roles;
import es.tew.persistence.DAO.UsuarioDAO;
import es.tew.persistence.Utils.DBHelper;

public class UsuarioDAOImpl implements UsuarioDAO{

    private static final String TABLE_NAME = "USUARIOS";

    /* ======================================================================
     *
     *     BASIC CRUD OPERATIONS
     * 
     * ====================================================================== 
    */

    @Override
    public void save(Usuario data)
    {
        // Insert a new Comentario record into the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO " + TABLE_NAME + " (DNI , PASSWD, ROL, NOMBRE, APELLIDOS) VALUES (?, ?, ?, ?, ?)"
                );
            ) {
                ps.setString(1, data.getDni());
                ps.setString(2, data.getPasswd());
                ps.setString(3, data.getRol().toString());
                ps.setString(4, data.getNombre());
                ps.setString(5, data.getApellidos());
            
                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void update(Usuario data)
    {
        // Update an existing Comentario record in the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE " + TABLE_NAME + " SET DNI = ?, PASSWD = ?, ROL = ?, NOMBRE = ?, APELLIDOS = ? WHERE DNI = ?"
                );
            ) {
                ps.setString(1, data.getDni());
                ps.setString(2, data.getPasswd());
                ps.setString(3, data.getRol().toString());
                ps.setString(4, data.getNombre());
                ps.setString(5, data.getApellidos());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void delete(Usuario data)
    {
        // Delete a Comentario record from the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM " + TABLE_NAME + " WHERE DNI = ?"
                );
            ) {
                ps.setString(1, data.getDni());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public List<Usuario> getAll()
    {
        // Retrieve all Comentario records from the database
        List<Usuario> usuarios = DBHelper.executeQuery(con -> {
            List<Usuario> result = new ArrayList<>();
            try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + TABLE_NAME)
            ) {
                while (rs.next()) {
                    result.add(new Usuario(
                        rs.getString("DNI"),
                        rs.getString("PASSWD"),
                        Roles.valueOf(rs.getString("ROL")),
                        rs.getString("NOMBRE"),
                        rs.getString("APELLIDOS")
                    ));
                }
            }
            return result;
        });

        // Return the list of Comentario objects
        return usuarios;
    }

    @Override
    public Optional<Usuario> getById(Object id) {
        return DBHelper.executeQuery(con -> {
            Usuario result = null;
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE DNI = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setObject(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        result = new Usuario(
                            rs.getString("DNI"),
                            rs.getString("PASSWD"),
                            Roles.valueOf(rs.getString("ROL")),
                            rs.getString("NOMBRE"),
                            rs.getString("APELLIDOS")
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
    public List<Usuario> getByRole(Usuario.Roles rol) {
        List<Usuario> tecnicos = DBHelper.executeQuery(con -> {
            List<Usuario> result = new ArrayList<>();
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE ROL = ?";
            
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setString(1, rol.toString());
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        result.add(new Usuario(
                            rs.getString("DNI"),
                            rs.getString("PASSWD"),
                            Roles.valueOf(rs.getString("ROL")),
                            rs.getString("NOMBRE"),
                            rs.getString("APELLIDOS")
                        ));
                    }
                }
            }
            return result;
        });

        return tecnicos;
    }

    @Override
    public Optional<Usuario> getByDniAndPassword(String dni, String password) {
        return DBHelper.executeQuery(con -> {
            Usuario result = null;
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE DNI = ? AND PASSWD = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setObject(1, dni);
                pstmt.setObject(2, password);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        result = new Usuario(
                            rs.getString("DNI"),
                            rs.getString("PASSWD"),
                            Roles.valueOf(rs.getString("ROL")),
                            rs.getString("NOMBRE"),
                            rs.getString("APELLIDOS")
                        );
                    }
                }
            }
            return Optional.ofNullable(result);
        });
    }
}
