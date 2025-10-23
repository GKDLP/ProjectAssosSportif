package epsi.b3.adhesion;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AdhesionApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdhesionApplication.class, args);
	}
	@Bean
  	public CommandLineRunner demo(AdherentRepository repository) {
    return (args) -> {
      // save a few Formations
      repository.save(new Adherent("Dumas", "Claire", "0778995574", "actif", LocalDateTime.now()));
      repository.save(new Adherent("Benaïd", "Karim", "0672778877", "actif", LocalDateTime.now()));
		};
	}	
}
