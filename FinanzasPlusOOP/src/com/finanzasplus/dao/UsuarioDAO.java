
package com.finanzasplus.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.finanzasplus.conexion.ConexionBD;
import com.finanzasplus.modelo.Usuario;

public class UsuarioDAO {


    public void insertar(Usuario usuario) {

        String sql = "INSERT INTO USUARIO "
                + "(nombre, correo, contrasena_hash, fecha_registro, estado) "
                + "VALUES (?, ?, ?, NOW(), ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario.getNombre());
            consulta.setString(2, usuario.getCorreo());
            consulta.setString(3, usuario.getContrasenaHash());
            consulta.setBoolean(4, usuario.isEstado());

            consulta.executeUpdate();

            System.out.println("Usuario registrado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
        }
    }

    
    public void consultar() {

        String sql = "SELECT * FROM USUARIO";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                System.out.println("ID: " + resultado.getInt("id_usuario"));
                System.out.println("Nombre: " + resultado.getString("nombre"));
                System.out.println("Correo: " + resultado.getString("correo"));
                System.out.println("Estado: " + resultado.getBoolean("estado"));

                System.out.println("--------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuarios: " + e.getMessage());
        }
    }

    
    public void actualizar(int id, String nombre, String correo) {

        String sql = "UPDATE USUARIO SET nombre = ?, correo = ? "
                + "WHERE id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, nombre);
            consulta.setString(2, correo);
            consulta.setInt(3, id);

            consulta.executeUpdate();

            System.out.println("Usuario actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public void eliminar(int id) {

        String sql = "DELETE FROM USUARIO WHERE id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            consulta.executeUpdate();

            System.out.println("Usuario eliminado.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

