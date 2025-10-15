package vallegrande.edu.pe.demo.controller;

import vallegrande.edu.pe.demo.model.Customer;
import vallegrande.edu.pe.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/v1/customers")
public class CustomerRestController {

    @Autowired
    private CustomerService customerService;

    // ... (El resto de tus métodos son correctos y se mantienen sin cambios) ...
    
    // ✅ Listar (GET)
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.findAll();
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }
    
    // ✅ Listar x Estado (GET)
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Customer>> getCustomersByStatus(@PathVariable String status) {
        return new ResponseEntity<>(customerService.findByStatus(status), HttpStatus.OK);
    }
    
    // ... (Métodos Listar x ID, Crear, Editar, Eliminar Lógico, Restaurar Lógico) ...

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Integer id) {
        Customer customer = customerService.findById(id).orElse(null);
        if (customer != null) {
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer newCustomer = customerService.save(customer);
        return new ResponseEntity<>(newCustomer, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Integer id, @RequestBody Customer customerDetails) {
        Customer updatedCustomer = customerService.update(id, customerDetails);
        if (updatedCustomer != null) {
            return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/delete/{id}") 
    public ResponseEntity<Void> logicalDeleteCustomer(@PathVariable Integer id) {
        customerService.logicalDelete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
    
    @PatchMapping("/restore/{id}")
    public ResponseEntity<Void> logicalRestoreCustomer(@PathVariable Integer id) {
        customerService.logicalRestore(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
    }
}