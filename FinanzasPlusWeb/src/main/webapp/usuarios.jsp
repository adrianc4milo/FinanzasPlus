
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Usuarios - FinanzasPlus</title>
</head>
<body>

    <h1>FinanzasPlus</h1>
    <h2>Usuarios registrados</h2>

    <%
        ArrayList<String[]> usuarios =
            (ArrayList<String[]>) request.getAttribute("usuarios");
    %>

    <table border="1" cellpadding="8">

        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Correo</th>
        </tr>

        <% if (usuarios != null) {
            for (String[] usuario : usuarios) {
        %>

        <tr>
            <td><%= usuario[0] %></td>
            <td><%= usuario[1] %></td>
            <td><%= usuario[2] %></td>
        </tr>

        <%  }
           } %>

    </table>

    <br>

    <a href="index.html">Volver al registro</a>

</body>
</html>
