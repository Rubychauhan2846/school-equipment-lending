package com.school.lending;

import com.school.lending.model.Equipment;
import com.school.lending.repository.EquipmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class EquipmentControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired EquipmentRepository equipmentRepo;

    @BeforeEach
    void setup() {
        equipmentRepo.deleteAll();
        equipmentRepo.save(new Equipment("Ball","Sports","Good",3));
    }

    @Test
    void listEquipment() throws Exception {
        mockMvc.perform(get("/api/equipment")).andExpect(status().isOk());
    }
}
