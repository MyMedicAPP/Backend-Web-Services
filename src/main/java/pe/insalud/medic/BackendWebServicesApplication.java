package pe.insalud.medic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BackendWebServicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendWebServicesApplication.class, args);
    }

}
