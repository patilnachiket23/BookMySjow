package com.nachiket.BookMyShow.repository;

import com.nachiket.BookMyShow.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City,Long> {
}