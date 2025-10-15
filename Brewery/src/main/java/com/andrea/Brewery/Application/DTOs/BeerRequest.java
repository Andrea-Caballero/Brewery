package com.andrea.Brewery.Application.DTOs;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeerRequest {
    private Long id;
    @NotBlank
    @Size(max = 50)
    private String name;
    @NotNull
    @DecimalMin(value = "0,01")
    private BigDecimal unitPrice;
}
