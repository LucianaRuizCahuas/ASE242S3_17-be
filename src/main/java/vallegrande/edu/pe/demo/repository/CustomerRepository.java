package vallegrande.edu.pe.demo.repository;

import vallegrande.edu.pe.demo.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    
    // 🔥 CORRECCIÓN FINAL: Cambiado de Character a String
    List<Customer> findByStatus(String status);
}