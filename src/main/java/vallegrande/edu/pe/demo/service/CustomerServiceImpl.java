package vallegrande.edu.pe.demo.service;

import vallegrande.edu.pe.demo.model.Customer;
import vallegrande.edu.pe.demo.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override 
    public List<Customer> findAll() { 
        return customerRepository.findAll(); 
    }
    
    @Override 
    public Optional<Customer> findById(Integer id) { 
        return customerRepository.findById(id); 
    }
    
    @Override 
    public List<Customer> findByStatus(String status) { 
        // Llama al repositorio que ya corregiste para usar String
        return customerRepository.findByStatus(status); 
    } 

    // ✅ Crear (POST)
    @Override
    public Customer save(Customer customer) {
        customer.setFechaRegistro(LocalDateTime.now()); 
        // Usa String
        customer.setStatus("1"); 
        return customerRepository.save(customer);
    }

    // ✅ Editar (PUT)
    @Override
    public Customer update(Integer id, Customer customerDetails) {
        return customerRepository.findById(id).map(customer -> {
            // Actualizar campos
            customer.setFirstName(customerDetails.getFirstName());
            customer.setLastName(customerDetails.getLastName());
            customer.setPhone(customerDetails.getPhone());
            customer.setEmail(customerDetails.getEmail());
            customer.setBirthDate(customerDetails.getBirthDate());
            return customerRepository.save(customer);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    // ✅ Eliminar (lógico) (PATCH)
    @Override
    public void logicalDelete(Integer id) {
        customerRepository.findById(id).ifPresentOrElse(customer -> {
            // Usa String
            customer.setStatus("0"); 
            customerRepository.save(customer);
        }, () -> {
            throw new RuntimeException("Cliente no encontrado para eliminar con ID: " + id);
        });
    }

    // ✅ Restaurar (lógico) (PATCH)
    @Override
    public void logicalRestore(Integer id) {
        customerRepository.findById(id).ifPresentOrElse(customer -> {
            // Usa String
            customer.setStatus("1"); 
            customerRepository.save(customer);
        }, () -> {
            throw new RuntimeException("Cliente no encontrado para restaurar con ID: " + id);
        });
    }
}