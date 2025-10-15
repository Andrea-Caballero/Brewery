package com.andrea.Brewery.web;

import com.andrea.Brewery.Application.DTOs.BeerResponse;
import com.andrea.Brewery.Application.DTOs.BeerRequest;
import com.andrea.Brewery.Application.Service.BeerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/beers")
public class BeerController {

    private final BeerService beerService;

    @PostMapping("/admin")
    public ResponseEntity<BeerResponse> create(@Valid @RequestBody BeerRequest request) {
        BeerResponse response = beerService.createBeer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<BeerResponse> update(@PathVariable Long id, @RequestBody BeerRequest request) {
        BeerResponse response = beerService.updateBeer(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        beerService.deleteBeer(id);
        return ResponseEntity.noContent().build(); }

//cliente
    @GetMapping("/cliente")
    public ResponseEntity<BeerResponse> calcularTotal(
            @RequestParam String name,
            @RequestParam int cantidad) {

        BeerResponse response = beerService.calcularTotal(name, cantidad);
        return ResponseEntity.ok(response);
    }
}
