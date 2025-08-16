package com.example.poolmaintenance.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name must not be Empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @Email(message = "valid email required")
    @Column(columnDefinition = "varchar(40) not null",unique = true)
    private String email;

    @NotEmpty(message = "phoneNumber must not be Empty")
    @Pattern(regexp = "^05\\d{8}$", message = "phoneNumber must start with 05 and be 10 digits long")
    @Column(columnDefinition = "varchar(10) not null",unique = true)
    private String phoneNumber;

    @NotEmpty(message = "city must not be Empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String city;
}
