package com.andrea.Brewery.Infrastructure.Repository;

import com.andrea.Brewery.Infrastructure.Entity.BeerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface BeerRepository extends JpaRepository<BeerEntity, Long> {
    boolean existsByName(String name);
    Optional<BeerEntity> findByName(String name);

}
