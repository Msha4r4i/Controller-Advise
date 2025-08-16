package com.example.poolmaintenance.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class PoolDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;


    @Column(columnDefinition = "int not null")
    private Integer userId;


    @NotNull(message = "length must not be null")
    @Positive(message = "length must be > 0")
    @Column(columnDefinition = "double not null")
    private Double length;

    @NotNull(message = "width must not be null")
    @Positive(message = "width must be > 0")
    @Column(columnDefinition = "double not null")
    private Double width;

    @NotNull(message = "depth must not be null")
    @Positive(message = "depth must be > 0")
    @Column(columnDefinition = "double not null")
    private Double depth;


    @NotEmpty(message = "waterCondition must not be Empty")
    @Pattern(regexp = "^(clean|needs cleaning)$", message = "waterCondition must be either 'clean' or 'needs cleaning'")
    @Column(columnDefinition = "varchar(30) not null")
    private String waterCondition;

    @NotEmpty(message = "equipmentCondition must not be Empty")
    @Pattern(regexp = "^(good|needs maintenance)$", message = "equipmentCondition must be either 'good' or 'needs maintenance'")
    @Column(columnDefinition = "varchar(30) not null")
    private String equipmentCondition;

    @NotEmpty(message = "filterStatus must not be Empty")
    @Pattern(regexp = "^(needs filter|no filter)$", message = "filterStatus must be one of the following: needs filter, no filter")
    @Column(columnDefinition = "varchar(20) not null")
    private String filterStatus = "no filter";

    @NotEmpty(message = "specialRequirements must not be Empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String specialRequirements = "no specialRequirements" ;


    @Column(columnDefinition = "varchar(255)")
    private String notes;

}
