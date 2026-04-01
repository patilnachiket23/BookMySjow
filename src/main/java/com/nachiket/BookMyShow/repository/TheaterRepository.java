package com.nachiket.BookMyShow.repository;

import com.nachiket.BookMyShow.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater,Long> {

    List<Theater> findByCityId(Long cityId);
}
