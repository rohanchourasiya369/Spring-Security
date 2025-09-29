package com.example.LibrarySecurity.controllerTest;

import com.example.LibrarySecurity.DTOs.BookDTO;
import com.example.LibrarySecurity.entity.Book;
import com.example.LibrarySecurity.repository.BookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class BookControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    private Book savedBook;

    @BeforeEach
    void setup() {
        repository.deleteAll(); // clean db
        savedBook = repository.save(new Book("Spring Boot Guide", "Author Name", true));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void getAllBooks_shouldReturnOk() throws Exception {
        mockMvc.perform(get("/library/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Spring Boot Guide"));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void addBook_shouldReturnCreated() throws Exception {
        BookDTO dto = new BookDTO(null, "New Book", "New Author", true);
        mockMvc.perform(post("/library/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void deleteBook_shouldReturnOk() throws Exception {
        mockMvc.perform(delete("/library/books/" + savedBook.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void getAllBooks_unauthenticated_shouldReturnUnauthorized() throws Exception {
        mockMvc.perform(get("/library/books"))
                .andExpect(status().isUnauthorized());
    }
}
