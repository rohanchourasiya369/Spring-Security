package com.example.LibrarySecurity.securityTest;

import com.example.LibrarySecurity.DTOs.BookDTO;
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

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class BookSecurityTesting {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BookRepository repository;

    private BookDTO sampleBook;

    @BeforeEach
    void setup() {
        repository.deleteAll(); // clean DB
        sampleBook = new BookDTO(null, "Spring Boot Guide", "Author Name", true);
    }

    @Test
    @WithMockUser(username = "member", roles = {"MEMBER"})
    void getBooks_asMember_shouldReturnOk() throws Exception {
        mockMvc.perform(get("/library/books"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "member", roles = {"MEMBER"})
    void addBook_asMember_shouldReturnForbidden() throws Exception {
        mockMvc.perform(post("/library/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleBook)))
                .andExpect(status().isForbidden());
    }
}
