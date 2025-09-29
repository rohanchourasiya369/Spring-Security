package com.example.LibrarySecurity.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BookDTO(
        Long id,
        @NotBlank(message = "Title Can't Blank")
        @Size(min = 3,max = 100,message = "Title should be between in given Range.")
        String title,
        @NotBlank(message = "Author Can't Blank")
        @Size(min = 5,max = 50,message = "Author should be between in given Range.")
        String author,
        Boolean available
) {}
