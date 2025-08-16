package com.example.poolmaintenance.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "companyId must not be null")
    @Column(columnDefinition = "int not null")
    private Integer companyId;



    @Column(columnDefinition = "int not null")
    private Integer userId;


    @NotEmpty(message = "text must not be Empty")
    @Column(columnDefinition = "varchar(250) not null")
    private String text;


    @NotNull(message = "rating must not be null")
    @Min(value = 0, message = "Rating must be between 0 and 5")
    @Max(value = 5, message = "Rating must be between 0 and 5")
    @Column(columnDefinition = "int not null")
    private Integer rating;


    @NotNull(message = "serviceDate must not be null")
    @Column(columnDefinition = "DATE")
    private LocalDate serviceDate = LocalDate.now();
}
