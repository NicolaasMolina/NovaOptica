import dao.ClienteDAO;
import modelo.Cliente;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        cliente.setNombre("Nicolas");
        cliente.setApellido("Molina");
        cliente.setTelefono("3209876543");
        cliente.setCorreo("nicolas@gmail.com");

        ClienteDAO clienteDAO = new ClienteDAO();

        clienteDAO.insertar(cliente);


    }

}