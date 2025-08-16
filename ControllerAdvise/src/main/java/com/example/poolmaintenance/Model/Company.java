package com.example.poolmaintenance.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "company name must not be Empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotEmpty(message = "services must not be Empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String services = "Full Pool Maintenance";


    @NotEmpty(message = "location must not be Empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String location;

    @NotEmpty(message = "contactInfo must not be Empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String contactInfo;


    @Transient
    private Double averageRating;
}
