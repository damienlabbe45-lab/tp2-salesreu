package com.example.demo;

import dao.ReserveRepository;
import dao.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(
        exclude = {
                org.springframework.boot.r2dbc.autoconfigure.R2dbcAutoConfiguration.class
        },
        excludeName = {
                "org.springframework.modulith.events.jpa.JpaEventPublicationAutoConfiguration",
                "org.springframework.modulith.events.jdbc.JdbcEventPublicationAutoConfiguration",
                "org.springframework.modulith.events.config.EventPublicationAutoConfiguration",
                "org.springframework.modulith.events.config.EventExternalizationAutoConfiguration"
        }
)
@EnableJpaRepositories(basePackages = "dao")
@EntityScan(basePackages = "entite")
public class DemoApplication implements CommandLineRunner {
    private final RoomRepository roomRepository;

    private final ReserveRepository reserveRepository;

    public DemoApplication(RoomRepository roomRepository, ReserveRepository reserveRepository) {
        this.roomRepository = roomRepository;
        this.reserveRepository = reserveRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }


    public void run(String... strings) {
        new ConsoleRouter(roomRepository, reserveRepository);
    }
}
