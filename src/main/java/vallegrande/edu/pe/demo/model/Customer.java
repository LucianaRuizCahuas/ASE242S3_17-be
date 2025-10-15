package vallegrande.edu.pe.demo.model;

import jakarta.persistence.*;
import lombok.Data; 
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Customer")
@Data 
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; 

    // 🔥 SIN COMILLAS y en minúsculas puras para coincidir con el script SQL
    @Column(name = "firstname", length = 100, nullable = false)
    private String firstName; 

    @Column(name = "lastname", length = 100, nullable = false)
    private String lastName; 

    @Column(name = "documenttype", length = 10, nullable = false)
    private String documentType; 

    @Column(name = "documentnum", length = 20, unique = true, nullable = false)
    private String documentNum; 

    @Column(name = "phone", length = 20)
    private String phone; 

    @Column(name = "email", length = 100, unique = true)
    private String email; 

    @Column(name = "fecharegistro", columnDefinition = "DATETIME2", nullable = false)
    private LocalDateTime fechaRegistro; 

    @Column(name = "birthdate", columnDefinition = "DATE")
    private LocalDate birthDate; 

    // Mantenemos la corrección ChHAR(1)
    @Column(name = "status", length = 1, nullable = false, columnDefinition = "char(1)") 
    private String status; 
}