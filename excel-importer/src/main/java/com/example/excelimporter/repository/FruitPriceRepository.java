package com.example.excelimporter.repository;

import com.example.excelimporter.model.FruitPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.Month;
import java.util.Optional;

@Repository
public interface FruitPriceRepository extends JpaRepository<FruitPrice, Long> {
    Optional<FruitPrice> findByFruitIgnoreCaseAndMonth(String fruit, Month month);
}
