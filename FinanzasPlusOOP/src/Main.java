

import java.util.Scanner;

import com.finanzasplus.modelo.Usuario;
import com.finanzasplus.dao.UsuarioDAO;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        int opcion;

        do {
            System.out.println("\nFINANZAS PLUS");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Consultar usuarios");
            System.out.println("3. Actualizar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Correo: ");
                    String correo = entrada.nextLine();

                    System.out.print("Contrasena: ");
                    String clave = entrada.nextLine();

                    Usuario usuario = new Usuario(nombre, correo, clave, true);
                    usuarioDAO.insertar(usuario);
                    break;

                case 2:
                    usuarioDAO.consultar();
                    break;

                case 3:
                    System.out.print("ID del usuario: ");
                    int idActualizar = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = entrada.nextLine();

                    System.out.print("Nuevo correo: ");
                    String nuevoCorreo = entrada.nextLine();

                    usuarioDAO.actualizar(idActualizar, nuevoNombre, nuevoCorreo);
                    break;

                case 4:
                    System.out.print("ID del usuario: ");
                    int idEliminar = entrada.nextInt();

                    usuarioDAO.eliminar(idEliminar);
                    break;

                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 5);

        entrada.close();
    }
}

