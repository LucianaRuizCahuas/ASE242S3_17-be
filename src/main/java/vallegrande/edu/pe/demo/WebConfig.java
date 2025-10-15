package vallegrande.edu.pe.demo;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/v1/**") // Aplica la regla a todos los endpoints bajo /api/v1
            .allowedOrigins("http://localhost:4200") // Permite la conexión desde el Front-end
            .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH") // Métodos necesarios para el CRUD
            .allowCredentials(true);
    }
}