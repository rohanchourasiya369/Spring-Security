package com.example.LibrarySecurity.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BookDTO(
        Long id,
        @NotBlank(message = "Title is required")
        @Size(min = 3,max = 100,message = "The title should fall inside the specified range.")
        String title,
        @NotBlank(message = "Author is required")
        @Size(min = 5,max = 50,message = "The Author should fall inside the specified range..")
        String author,
        Boolean available
) {}
