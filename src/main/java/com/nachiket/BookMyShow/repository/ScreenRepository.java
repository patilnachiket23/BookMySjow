package com.nachiket.BookMyShow.repository;

import com.nachiket.BookMyShow.entity.Screen;
import com.nachiket.BookMyShow.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen,Long> {

    List<Screen> findByTheaterId(Long theaterId);
}