package episs.unaj.com.theproyect.Cliente.controller;

import episs.unaj.com.theproyect.Cliente.entity.Cliente;
import episs.unaj.com.theproyect.Cliente.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    // CONSTRUCTOR CORREGIDO AQUÍ: Debe llamarse exactamente como la clase
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // 💾 CREAR
    @PostMapping
    public Cliente guardar(@RequestBody Cliente cliente) {
        return clienteService.guardarCliente(cliente);
    }

    // 📖 Leer (todos)
    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listarClientes();
    }

    // 📖 Leer (por ID)
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Integer id) {
        Cliente cliente = clienteService.obtenerClientePorId(id);
        return (cliente != null) ? ResponseEntity.ok(cliente) : ResponseEntity.notFound().build();
    }

    // ✏️ Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Integer id, @RequestBody Cliente clienteActualizado) {
        Cliente actualizado = clienteService.actualizarCliente(id, clienteActualizado);
        return (actualizado != null) ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    // 🗑️ Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
