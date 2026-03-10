package com.example.spring.DTO;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Addstudentrequestdto {
     @NotBlank(message ="name is required")
    private  String name;
    @Email
    @NotBlank(message = "email is required")
    private  String email;
}
