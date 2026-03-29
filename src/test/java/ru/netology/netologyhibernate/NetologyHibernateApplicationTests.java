package ru.netology.netologyhibernate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class NetologyHibernateApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnPersonsByCity() throws Exception {
        mockMvc.perform(get("/persons/by-city").param("city", "MOSCOW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].cityOfLiving").value("MOSCOW"));
    }

    @Test
    void shouldReturnPersonsYoungerThanAgeSortedAsc() throws Exception {
        mockMvc.perform(get("/persons/by-age").param("age", "29"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].age").value(25))
                .andExpect(jsonPath("$[1].age").value(28));
    }

    @Test
    void shouldReturnPersonByNameAndSurname() throws Exception {
        mockMvc.perform(get("/persons/by-name-surname")
                        .param("name", "Ivan")
                        .param("surname", "Ivanov"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ivan"))
                .andExpect(jsonPath("$.surname").value("Ivanov"));
    }

}
