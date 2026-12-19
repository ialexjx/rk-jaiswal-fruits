package com.rkjaiswal.fruits;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.containsString;

@SpringBootTest
@AutoConfigureMockMvc
class RkJaiswalFruitsApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homePageLoadsWithBrandAndDetails() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("RK &amp; Jaiswal")))
                .andExpect(content().string(containsString("6386643860")))
                .andExpect(content().string(containsString("Barhaj Road")))
                .andExpect(content().string(containsString("Gorakhpur")))
                .andExpect(content().string(containsString("Azamgarh")))
                .andExpect(content().string(containsString("Akshat Jaiswal")))
                .andExpect(content().string(containsString("roast-compare")))
                .andExpect(content().string(containsString("fruit-quiz")));
    }

    @Test
    void ownersPageLoadsBothOwners() throws Exception {
        mockMvc.perform(get("/owners"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Rahul Jaiswal")))
                .andExpect(content().string(containsString("Ashok Jaiswal")))
                .andExpect(content().string(containsString("Akshat Jaiswal")))
                .andExpect(content().string(containsString("2019")));
    }

    @Test
    void apiEndpointsRespondProperly() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FRESH_AND_OPEN"));

        mockMvc.perform(get("/api/gyan"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quote").exists());

        mockMvc.perform(get("/api/fruits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").exists());
    }
}
