package com.example.demo.payloads;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class CategoryDto {

    private Integer categoryId;

    @NotBlank
    @Size(min = 4 , message = "Category Title should be of minimum 4 characters")
    private String categoryTitle;

    @NotBlank
    @Size(min = 10 , message = "Category Description should be of minimum 10 characters")
    private String categoryDescription;

}
