package com.example.poolmaintenance.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class ServiceBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "companyId must not be null")
    @Column(columnDefinition = "int not null")
    private Integer companyId;

    @NotNull(message = "serviceDate must not be null")
    @Column(columnDefinition = "DATE")
    private LocalDate serviceDate = LocalDate.now();

    @Pattern(regexp = "^(morning|afternoon|evening)$", message = "preferredTime must be one of: morning, afternoon, evening")
    @Column(columnDefinition = "varchar(15) not null")
    private String preferredTime = "morning";

    @Pattern(regexp = "^(cash|card|transfer)$", message = "paymentMethod must be one of: cash, card, transfer")
    @Column(columnDefinition = "varchar(10) not null")
    private String paymentMethod = "cash";

    @NotEmpty(message = "details must not be Empty")
    @Column(columnDefinition = "varchar(200) not null")
    private String details;


    @NotEmpty(message = "status must not be Empty")
    @Pattern(regexp = "^(pending|completed|cancelled|accepted)$", message = "status must be one of the following: pending, completed, cancelled, accepted")
    @Column(columnDefinition = "varchar(20) not null")
    private String status = "pending" ;

    private Double price;


}
