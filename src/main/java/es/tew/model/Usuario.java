package es.tew.model;

public class Usuario {
    public String dni;
    public String passwd;
    public Roles rol;
    public String nombre;
    public String apellidos;
    
    public enum Roles { ADMIN, TECNICO, USER }

    public Usuario() {}

    public Usuario(String dni, String passwd, Roles rol, String nombre, String apellidos)
    {
        this.dni = dni;
        this.passwd = passwd;
        this.rol = rol;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public Roles getRol() {
        return rol;
    }

    public void setRol(Roles rol) {
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    
}
