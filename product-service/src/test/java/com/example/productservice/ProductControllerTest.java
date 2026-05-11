package com.example.productservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class ProductControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;

    @Test
    void listProducts_returnsEmptyList() throws Exception {
        mockMvc.perform(get("/products"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void createProduct_returnsCreatedProduct() throws Exception {
        Product p = new Product("Widget", new BigDecimal("9.99"));
        mockMvc.perform(post("/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(p)))
               .andExpect(status().isCreated())
               .andExpect(jsonPath("$.id", notNullValue()))
               .andExpect(jsonPath("$.name", is("Widget")))
               .andExpect(jsonPath("$.price", is(9.99)));
    }

    @Test
    void getProduct_returnsProduct() throws Exception {
        Product p = new Product("Gadget", new BigDecimal("19.99"));
        String body = mockMvc.perform(post("/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(p)))
               .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readValue(body, Product.class).getId();

        mockMvc.perform(get("/products/" + id))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.name", is("Gadget")));
    }

    @Test
    void getProduct_notFound_returns404() throws Exception {
        mockMvc.perform(get("/products/999"))
               .andExpect(status().isNotFound());
    }

    @Test
    void updateProduct_returnsUpdatedProduct() throws Exception {
        Product p = new Product("Old", new BigDecimal("1.00"));
        String body = mockMvc.perform(post("/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(p)))
               .andReturn().getResponse().getContentAsString();
        Long id = objectMapper.readValue(body, Product.class).getId();

        Product updated = new Product("New", new BigDecimal("2.00"));
        mockMvc.perform(put("/products/" + id)
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(updated)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.name", is("New")))
               .andExpect(jsonPath("$.price", is(2.0)));
    }

    @Test
    void updateProduct_notFound_returns404() throws Exception {
        Product p = new Product("X", new BigDecimal("1.00"));
        mockMvc.perform(put("/products/999")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(p)))
               .andExpect(status().isNotFound());
    }

    @Test
    void deleteProduct_returns204() throws Exception {
        Product p = new Product("Trash", new BigDecimal("0.01"));
        String body = mockMvc.perform(post("/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(p)))
               .andReturn().getResponse().getContentAsString();
        Long id = objectMapper.readValue(body, Product.class).getId();

        mockMvc.perform(delete("/products/" + id))
               .andExpect(status().isNoContent());

        mockMvc.perform(get("/products/" + id))
               .andExpect(status().isNotFound());
    }

    @Test
    void deleteProduct_notFound_returns404() throws Exception {
        mockMvc.perform(delete("/products/999"))
               .andExpect(status().isNotFound());
    }
}
