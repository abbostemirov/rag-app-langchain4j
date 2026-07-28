package uz.sd.ragapplangchain4j;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class RagAppLangchain4jApplication {

    public static void main(String[] args) {
        SpringApplication.run(RagAppLangchain4jApplication.class, args);
    }

}
