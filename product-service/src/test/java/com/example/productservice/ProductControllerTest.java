package com.example.productservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class ProductControllerTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    @Test
    void listProducts_empty() throws Exception {
        mvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void createProduct_returns201WithBody() throws Exception {
        var body = """
                {"name":"Widget","price":9.99,"description":"A widget"}
                """;
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Widget"));
    }

    @Test
    void getProduct_found() throws Exception {
        var body = """
                {"name":"Gadget","price":4.99,"description":"A gadget"}
                """;
        var result = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(body))
                .andReturn();
        var id = json.readTree(result.getResponse().getContentAsString()).get("id").asLong();

        mvc.perform(get("/api/products/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Gadget"));
    }

    @Test
    void getProduct_notFound() throws Exception {
        mvc.perform(get("/api/products/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateProduct_found() throws Exception {
        var create = """
                {"name":"Old","price":1.0,"description":""}
                """;
        var result = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(create))
                .andReturn();
        var id = json.readTree(result.getResponse().getContentAsString()).get("id").asLong();

        var update = """
                {"name":"New","price":2.0,"description":"updated"}
                """;
        mvc.perform(put("/api/products/" + id).contentType(MediaType.APPLICATION_JSON).content(update))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New"));
    }

    @Test
    void updateProduct_notFound() throws Exception {
        var body = """
                {"name":"X","price":1.0,"description":""}
                """;
        mvc.perform(put("/api/products/999").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteProduct_found() throws Exception {
        var create = """
                {"name":"ToDelete","price":1.0,"description":""}
                """;
        var result = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(create))
                .andReturn();
        var id = json.readTree(result.getResponse().getContentAsString()).get("id").asLong();

        mvc.perform(delete("/api/products/" + id))
                .andExpect(status().isNoContent());

        mvc.perform(get("/api/products/" + id))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteProduct_notFound() throws Exception {
        mvc.perform(delete("/api/products/999"))
                .andExpect(status().isNotFound());
    }
}
