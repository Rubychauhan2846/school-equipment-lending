package com.school.lending;

import com.school.lending.model.Equipment;
import com.school.lending.model.User;
import com.school.lending.repository.EquipmentRepository;
import com.school.lending.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(UserRepository userRepo, EquipmentRepository equipmentRepo) {
        return args -> {
            if (userRepo.count() == 0) {
                userRepo.save(new User("admin","adminpass","ADMIN"));
                userRepo.save(new User("student","studpass","STUDENT"));
                userRepo.save(new User("staff","staffpass","STAFF"));
            }
            if (equipmentRepo.count() == 0) {
                equipmentRepo.save(new Equipment("Football","Sports","Good",5));
                equipmentRepo.save(new Equipment("Microscope","Lab","Good",3));
                equipmentRepo.save(new Equipment("DSLR Camera","Media","Fair",2));
            }
        };
    }
}
