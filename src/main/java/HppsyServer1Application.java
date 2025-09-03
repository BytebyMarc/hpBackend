package com.example.hppsyserver1;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class HppsyServer1Application {

    private static final Logger log = LoggerFactory.getLogger(HppsyServer1Application.class);

    public static void main(String[] args) {
        SpringApplication.run(HppsyServer1Application.class, args);
    }

    @Bean
    CommandLineRunner verifyDb(JdbcTemplate jdbc) {
        return args -> {
            try {
                String version = jdbc.queryForObject("SELECT version()", String.class);
                log.info("✅ Database connection OK. Version: {}", version);
            } catch (Exception e) {
                log.error("❌ Database connection FAILED: {}", e.getMessage(), e);
                // Re-throw to fail fast if desired:
                // throw e;
            }
        };
    }
}
