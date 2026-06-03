package episs.unaj.com.theproyect.Cliente.repository;

import episs.unaj.com.theproyect.Cliente.entity.Cliente; // Import corregido con la ruta correcta
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
