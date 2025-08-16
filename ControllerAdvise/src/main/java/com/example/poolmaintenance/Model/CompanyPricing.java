package com.example.poolmaintenance.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class CompanyPricing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "int not null", unique = true)
    private Integer companyId;

    @PositiveOrZero(message ="smallPrice must be more 0")
    @Column(columnDefinition = "double not null")
    private Double smallPrice;

    @PositiveOrZero(message ="mediumPrice must be more 0")
    @Column(columnDefinition = "double not null")
    private Double mediumPrice;

    @PositiveOrZero(message ="largePrice must be more 0")
    @Column(columnDefinition = "double not null")
    private Double largePrice;

    @PositiveOrZero(message ="cleaningFee must be more 0")
    @Column(columnDefinition = "double not null")
    private Double cleaningFee;

    @PositiveOrZero(message ="filterFee must be more 0")
    @Column(columnDefinition = "double not null")
    private Double filterFee;

}
