package com.finanzasplus.modelo;

public class Usuario {


    private int idUsuario;
    private String nombre;
    private String correo;
    private String contrasenaHash;
    private boolean estado;

    public Usuario(String nombre, String correo,
                   String contrasenaHash, boolean estado) {

        this.nombre = nombre;
        this.correo = correo;
        this.contrasenaHash = contrasenaHash;
        this.estado = estado;
    }

    
    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public boolean isEstado() {
        return estado;
    }


    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}