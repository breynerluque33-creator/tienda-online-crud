package episs.unaj.com.theproyect.Cliente.service;

import episs.unaj.com.theproyect.Cliente.entity.Cliente;
import java.util.List;

public interface ClienteService {
    List<Cliente> listarClientes();
    Cliente guardarCliente(Cliente cliente);
    Cliente obtenerClientePorId(Integer id);
    Cliente actualizarCliente(Integer id, Cliente clienteActualizado);
    void eliminarCliente(Integer id);
}



