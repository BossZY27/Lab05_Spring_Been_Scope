package com.pakin.coffeemenu;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CoffeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldSupportCoffeeMenuCrudFlow() throws Exception {
        mockMvc.perform(get("/coffees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value("Espresso"))
                .andExpect(jsonPath("$[1].name").value("Latte"));

        mockMvc.perform(get("/coffees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Espresso"))
                .andExpect(jsonPath("$.price").value(45.0));

        mockMvc.perform(post("/coffees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Cappuccino\",\"price\":60.0}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.name").value("Cappuccino"))
                .andExpect(jsonPath("$.price").value(60.0));

        mockMvc.perform(get("/coffees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));

        mockMvc.perform(put("/coffees/2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Latte\",\"price\":50.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.price").value(50.0));

        mockMvc.perform(delete("/coffees/3"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/coffees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void shouldReturnNotFoundWhenCoffeeDoesNotExist() throws Exception {
        mockMvc.perform(get("/coffees/99"))
                .andExpect(status().isNotFound());

        mockMvc.perform(put("/coffees/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Unknown\",\"price\":1.0}"))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/coffees/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldSearchCoffeeByName() throws Exception {
        mockMvc.perform(get("/coffees/search").param("name", "lat"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Latte"));
    }
}
