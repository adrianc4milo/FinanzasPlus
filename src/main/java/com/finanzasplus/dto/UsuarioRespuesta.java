
package com.finanzasplus.dto;

public class UsuarioRespuesta {

    private Integer idUsuario;
    private String nombre;
    private String correo;

    public UsuarioRespuesta(Integer idUsuario, String nombre, String correo) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}

