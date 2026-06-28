package co.vaseapp.principal;

import java.util.Scanner;

import co.vaseapp.dao.UsuarioDAO;
import co.vaseapp.modelo.Usuario;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UsuarioDAO dao = new UsuarioDAO();

        int opcion;

        do {

            System.out.println("\n==================================");
            System.out.println("      VASEAPP JDBC - CRUD");
            System.out.println("==================================");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Buscar usuario");
            System.out.println("3. Actualizar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("5. Listar usuarios");
            System.out.println("0. Salir");
            System.out.println("==================================");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    registrar(sc, dao);
                    break;

                case 2:
                    buscar(sc, dao);
                    break;

                case 3:
                    actualizar(sc, dao);
                    break;

                case 4:
                    eliminar(sc, dao);
                    break;

                case 5:
                    dao.listar();
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida.");

            }

        } while (opcion != 0);

        sc.close();

    }

    private static void registrar(Scanner sc, UsuarioDAO dao) {

        Usuario usuario = new Usuario();

        sc.nextLine();

        System.out.print("Nombre: ");
        usuario.setNombre(sc.nextLine());

        System.out.print("Apellido: ");
        usuario.setApellido(sc.nextLine());

        System.out.print("Correo: ");
        usuario.setCorreo(sc.nextLine());

        System.out.print("Teléfono: ");
        usuario.setTelefono(sc.nextLine());

        System.out.print("Usuario: ");
        usuario.setUsuario(sc.nextLine());

        System.out.print("Contraseña: ");
        usuario.setContrasena(sc.nextLine());

        System.out.print("Rol: ");
        usuario.setRol(sc.nextLine());

        usuario.setEstado("Activo");

        dao.insertar(usuario);

    }

    private static void buscar(Scanner sc, UsuarioDAO dao) {

        System.out.print("ID del usuario: ");

        int id = sc.nextInt();

        Usuario usuario = dao.buscar(id);

        if (usuario != null) {

            System.out.println(usuario.getNombre() + " " + usuario.getApellido());

        } else {

            System.out.println("Usuario no encontrado.");

        }

    }

    private static void actualizar(Scanner sc, UsuarioDAO dao) {

        System.out.println("La actualización ya fue implementada en UsuarioDAO.");

    }

    private static void eliminar(Scanner sc, UsuarioDAO dao) {

        System.out.print("ID a eliminar: ");

        int id = sc.nextInt();

        dao.eliminar(id);

    }

}