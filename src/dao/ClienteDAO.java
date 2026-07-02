package dao;

import conexion.ConexionBD;
import modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteDAO {

    public void insertar(Cliente cliente) {

        try {

        Connection conexion = ConexionBD.conectar();


        String sql = "INSERT INTO clientes (nombre, apellido, telefono, correo) VALUES (?, ?, ?, ?)";

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, cliente.getNombre());
        ps.setString(2, cliente.getApellido());
        ps.setString(3, cliente.getTelefono());
        ps.setString(4, cliente.getCorreo());

        ps.executeUpdate();

        System.out.println("Cliente registrado");

        conexion.close();
        
    } catch (Exception e) {
        System.out.println(e.getMessage());

    }
    }

    public void consultar() {

        try {

        Connection conexion = ConexionBD.conectar();

        String sql = "SELECT * FROM clientes";

        PreparedStatement ps = conexion.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

           System.out.println(
                   rs.getInt("id_cliente") + " " +
                   rs.getString("nombre") + " " +
                   rs.getString("apellido") + " " +
                   rs.getString("telefono") + " " +
                   rs.getString("correo")
    );

    }   
    conexion.close();

    } catch (Exception e) {

        System.out.println(e.getMessage());

    }    

    }

    public void actualizar(Cliente cliente) {

        try {

    Connection conexion = ConexionBD.conectar();

    String sql = "UPDATE clientes SET nombre = ?, apellido = ?, telefono = ?, correo = ? WHERE id_cliente = ?";

    PreparedStatement ps = conexion.prepareStatement(sql);

    ps.setString(1, cliente.getNombre());
    ps.setString(2, cliente.getApellido());
    ps.setString(3, cliente.getTelefono());
    ps.setString(4, cliente.getCorreo());
    ps.setInt(5, cliente.getIdCliente());

    ps.executeUpdate();

    System.out.println("Cliente actualizado");

    conexion.close();

    } catch (Exception e) {

    System.out.println(e.getMessage());

    }
    }

    public void eliminar(int idCliente) {

        try {

    Connection conexion = ConexionBD.conectar();

    String sql = "DELETE FROM clientes WHERE id_cliente = ?";

    PreparedStatement ps = conexion.prepareStatement(sql);

    ps.setInt(1, idCliente);

   ps.executeUpdate();

   System.out.println("Cliente eliminado");

   conexion.close();

    } catch (Exception e) {

    System.out.println(e.getMessage());

    } 
    }
}