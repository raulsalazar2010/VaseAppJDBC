package co.vaseapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import co.vaseapp.conexion.ConexionBD;
import co.vaseapp.modelo.Usuario;

public class UsuarioDAO {

    // INSERTAR
    public boolean insertar(Usuario usuario) {

        String sql = "INSERT INTO usuarios(nombre, apellido, correo, telefono, usuario, contrasena, rol, estado) VALUES(?,?,?,?,?,?,?,?)";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getUsuario());
            ps.setString(6, usuario.getContrasena());
            ps.setString(7, usuario.getRol());
            ps.setString(8, usuario.getEstado());

            ps.executeUpdate();

            ps.close();
            conexion.close();

            System.out.println("Usuario registrado correctamente.");

            return true;

        } catch (SQLException e) {

            System.out.println("ERROR AL INSERTAR");
            e.printStackTrace();

            return false;
        }

    }

    // BUSCAR
    public Usuario buscar(int id) {

        Usuario usuario = null;

        String sql = "SELECT * FROM usuarios WHERE id_usuario=?";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                usuario = new Usuario();

                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setUsuario(rs.getString("usuario"));
                usuario.setContrasena(rs.getString("contrasena"));
                usuario.setRol(rs.getString("rol"));
                usuario.setEstado(rs.getString("estado"));

            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return usuario;

    }

    // ACTUALIZAR
    public boolean actualizar(Usuario usuario) {

        String sql = "UPDATE usuarios SET nombre=?,apellido=?,correo=?,telefono=?,usuario=?,contrasena=?,rol=?,estado=? WHERE id_usuario=?";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getUsuario());
            ps.setString(6, usuario.getContrasena());
            ps.setString(7, usuario.getRol());
            ps.setString(8, usuario.getEstado());
            ps.setInt(9, usuario.getIdUsuario());

            ps.executeUpdate();

            ps.close();
            conexion.close();

            System.out.println("Usuario actualizado correctamente.");

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }

    }

    // ELIMINAR
    public boolean eliminar(int id) {

        String sql = "DELETE FROM usuarios WHERE id_usuario=?";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            ps.close();
            conexion.close();

            System.out.println("Usuario eliminado correctamente.");

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }

    }

    // LISTAR
    public void listar() {

        String sql = "SELECT * FROM usuarios";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("-------------------------------------------");
                System.out.println("ID: " + rs.getInt("id_usuario"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Apellido: " + rs.getString("apellido"));
                System.out.println("Correo: " + rs.getString("correo"));
                System.out.println("Telefono: " + rs.getString("telefono"));
                System.out.println("Usuario: " + rs.getString("usuario"));
                System.out.println("Contraseña: " + rs.getString("contrasena"));
                System.out.println("Rol: " + rs.getString("rol"));
                System.out.println("Estado: " + rs.getString("estado"));

            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}