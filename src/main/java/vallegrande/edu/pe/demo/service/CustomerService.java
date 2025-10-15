package vallegrande.edu.pe.demo.service;

import vallegrande.edu.pe.demo.model.Customer;
import java.util.List;
import java.util.Optional;

// Define el contrato de las operaciones CRUD
public interface CustomerService {
    
    // READ
    List<Customer> findAll();
    Optional<Customer> findById(Integer id);
    
    // 🔥 CORRECCIÓN CLAVE: Cambiado de Character a String para sincronizar con la entidad
    List<Customer> findByStatus(String status);
    
    // CREATE
    Customer save(Customer customer);
    
    // UPDATE
    Customer update(Integer id, Customer customerDetails);
    
    // DELETE (Lógico)
    void logicalDelete(Integer id); 

    // RESTORE (Lógico)
    void logicalRestore(Integer id); 
}