package chnu.edu.inno.config;

import org.javers.spring.auditable.AuthorProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JaversConfig {

    @Bean
    public AuthorProvider provideJaversAuthor() {
        return () -> System.getProperty("user.name", "Admin");
    }
}
