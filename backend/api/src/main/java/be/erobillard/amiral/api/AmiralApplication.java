package be.erobillard.amiral.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "be.erobillard.amiral")
@EntityScan("be.erobillard.amiral.dl.entities")
@EnableJpaRepositories(basePackages = "be.erobillard.amiral.dal")
public class AmiralApplication {

    public static void main(String[] args) {
        SpringApplication.run(AmiralApplication.class, args);
    }

}
