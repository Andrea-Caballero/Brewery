package com.andrea.Brewery.Infrastructure.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "beer")
@Data
public class BeerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50, nullable = false, unique = true)
    private String name;
    private int cantidad;
    @Column(name = "unit_price", nullable = false,precision = 10, scale = 2)
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;

}
