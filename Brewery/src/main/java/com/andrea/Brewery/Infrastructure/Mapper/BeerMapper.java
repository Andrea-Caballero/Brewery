package com.andrea.Brewery.Infrastructure.Mapper;

import com.andrea.Brewery.Application.DTOs.BeerResponse;
import com.andrea.Brewery.Application.DTOs.BeerRequest;
import com.andrea.Brewery.Infrastructure.Entity.BeerEntity;
import org.springframework.stereotype.Component;

    @Component
    public class BeerMapper {
        public BeerEntity toEntity(BeerRequest r) {
            BeerEntity entity = new BeerEntity();
            entity.setName(r.getName());
            entity.setUnitPrice(r.getUnitPrice());
            return entity;
        }

        public BeerResponse toResponse(BeerEntity e) {
            return new BeerResponse(
                    e.getName(),
                    e.getCantidad(),
                    e.getTotalPrice()
            );
        }
    }
