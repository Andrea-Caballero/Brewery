package com.andrea.Brewery.Application.Service;

import com.andrea.Brewery.Application.DTOs.BeerResponse;
import com.andrea.Brewery.Application.DTOs.BeerRequest;
import com.andrea.Brewery.Domain.Exception.ConflictException;
import com.andrea.Brewery.Domain.Exception.NotFoundException;
import com.andrea.Brewery.Infrastructure.Entity.BeerEntity;
import com.andrea.Brewery.Infrastructure.Mapper.BeerMapper;
import com.andrea.Brewery.Infrastructure.Repository.BeerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class BeerService {

    private final BeerRepository beerRepository;
    private final BeerMapper beerMapper;

    public BeerResponse createBeer(BeerRequest request){
        if (beerRepository.existsByName(request.getName())){
            throw new ConflictException("El nombre de la cerveza ya existe");
        }
        BeerEntity entity = beerMapper.toEntity(request);
        BeerEntity saved = beerRepository.save(entity);
        return beerMapper.toResponse(saved);
    }
    public BeerResponse updateBeer(Long id, BeerRequest request) {
        if (!beerRepository.existsById(id)) {
            throw new NotFoundException("El id no existe");
        }

        BeerEntity entity = beerMapper.toEntity(request);
        entity.setId(id);

        BeerEntity updated = beerRepository.save(entity);
        return beerMapper.toResponse(updated);
    }
    public void deleteBeer(Long id) {
        BeerEntity entity = beerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Id no encontrada"));

        beerRepository.delete(entity);
    }

    public BeerResponse calcularTotal(String name, int cantidad){
        BeerEntity brewery = beerRepository.findByName(name)
                .orElseThrow(()-> new NotFoundException("No existe esa cerveza"));

        BigDecimal totalprice  = brewery.getUnitPrice().multiply(BigDecimal.valueOf(cantidad));

        return new BeerResponse(brewery.getName(),cantidad,totalprice);
    }
}
