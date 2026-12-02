
package com.finanzasplus.servlet;

import com.finanzasplus.conexion.ConexionBD;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {

   
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<String[]> usuarios = new ArrayList<>();

        String sql = "SELECT id_usuario, nombre, correo FROM USUARIO";

        try (Connection conexion = ConexionBD.conectar()) {

            PreparedStatement consulta = conexion.prepareStatement(sql);
            ResultSet resultado = consulta.executeQuery();

            while (resultado.next()) {

                String[] usuario = {
                    resultado.getString("id_usuario"),
                    resultado.getString("nombre"),
                    resultado.getString("correo")
                };

                usuarios.add(usuario);
            }

            request.setAttribute("usuarios", usuarios);
            request.getRequestDispatcher("usuarios.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            response.getWriter().println(
                "Error al consultar usuarios: " + e.getMessage()
            );
        }
    }


    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        String sql = "INSERT INTO USUARIO "
                + "(nombre, correo, contrasena_hash, fecha_registro, estado) "
                + "VALUES (?, ?, ?, NOW(), TRUE)";

        try (Connection conexion = ConexionBD.conectar()) {

            PreparedStatement insertar = conexion.prepareStatement(sql);

            insertar.setString(1, nombre);
            insertar.setString(2, correo);
            insertar.setString(3, contrasena);

            insertar.executeUpdate();

            response.sendRedirect("usuarios?registro=ok");

        } catch (Exception e) {
            response.getWriter().println(
                "Error al registrar usuario: " + e.getMessage()
            );
        }
    }
}
