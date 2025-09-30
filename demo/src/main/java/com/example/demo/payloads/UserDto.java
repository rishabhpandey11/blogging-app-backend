package com.example.demo.payloads;


import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class UserDto {

    private  int id;
    @NotEmpty
    @Size(min = 4 , message = "Name cannot be null")
    private String name;

    @Email(message = "Email should be valid")
    @NotEmpty(message = "Email cannot be null")
    private String email;

    @NotEmpty(message = "Password should be valid")
    @Size(min = 4, max = 10, message = "Password should be min of 4 characters and maximum of 10 characters")
    //@Pattern(regexp = )  for specific pattern of password
    private String password;

    @NotNull(message = "About cannot be null")
    private String about;


}
