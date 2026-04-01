package com.pgfinder.backend.config;

import com.pgfinder.backend.entity.Pg;
import com.pgfinder.backend.entity.Room;
import com.pgfinder.backend.entity.User;
import com.pgfinder.backend.repository.PgRepository;
import com.pgfinder.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DatabaseSeeder {

    @Bean
    public CommandLineRunner seedDatabase(UserRepository userRepository, PgRepository pgRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                User owner = new User();
                owner.setName("Admin Owner");
                owner.setEmail("owner@example.com");
                owner.setPassword("password");
                owner.setRole("OWNER");
                userRepository.save(owner);

                Pg pg1 = new Pg();
                pg1.setName("Premium Stay PG");
                pg1.setLocation("Kondapur");
                pg1.setAddress("123 Main St, Kondapur");
                pg1.setDescription("A luxurious stay for professionals.");
                pg1.setBasePrice(8000);
                pg1.setOwner(owner);

                Pg pg2 = new Pg();
                pg2.setName("Luxury Living PG");
                pg2.setLocation("Gachibowli");
                pg2.setAddress("456 Oak St, Gachibowli");
                pg2.setDescription("Experience amazing living inside the IT hub.");
                pg2.setBasePrice(9500);
                pg2.setOwner(owner);

                Pg pg3 = new Pg();
                pg3.setName("Comfort Zone");
                pg3.setLocation("Madhapur");
                pg3.setAddress("789 Pine St, Madhapur");
                pg3.setDescription("Fully furnished comfort zone for techies.");
                pg3.setBasePrice(7500);
                pg3.setOwner(owner);
                Room r1 = new Room(null, pg1, "SINGLE", 12000.0, true);
                Room r2 = new Room(null, pg1, "DOUBLE", 8000.0, true);
                Room r3 = new Room(null, pg1, "SHARED", 6000.0, false);
                pg1.setRooms(List.of(r1, r2, r3));

                Room r4 = new Room(null, pg2, "SINGLE", 14000.0, true);
                Room r5 = new Room(null, pg2, "DOUBLE", 9500.0, true);
                pg2.setRooms(List.of(r4, r5));

                Room r6 = new Room(null, pg3, "SHARED", 7500.0, true);
                pg3.setRooms(List.of(r6));

                pgRepository.saveAll(List.of(pg1, pg2, pg3));
                System.out.println("Seeded initial PGs into the database.");
            }
        };
    }
}
