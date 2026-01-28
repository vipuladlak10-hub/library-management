package com.library.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @NotNull
    private Integer id;

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotNull
    private Integer year;
}
