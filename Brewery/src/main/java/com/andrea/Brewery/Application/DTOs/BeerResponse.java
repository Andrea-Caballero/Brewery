package com.andrea.Brewery.Application.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BeerResponse {
    private String name;
    private int cantidad;
    private BigDecimal totalPrice;
}
