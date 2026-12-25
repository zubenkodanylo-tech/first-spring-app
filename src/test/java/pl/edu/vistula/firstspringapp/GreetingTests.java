package pl.edu.vistula.firstspringapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class GreetingTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void textAndGreetingPage() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Spring application")));
        mvc.perform(get("/greeting"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hello, World!")));
        mvc.perform(get("/greeting").param("name", "Danylo"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hello, Danylo!")));
        mvc.perform(get("/images/vistula.png"))
                .andExpect(status().isOk());
    }
}
