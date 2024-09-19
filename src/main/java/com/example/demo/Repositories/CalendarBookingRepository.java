package com.example.demo.Repositories;

import java.time.LocalDate;
import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Calendar;

@EnableJpaRepositories

@Repository
public interface CalendarBookingRepository extends JpaRepository<Calendar, Long> {
    List<Calendar> findByUserId(Integer user_id);
    List<Calendar> findByDateDebut(LocalDate dateDebut);
    List<Calendar> findByCause(String Cause);



}
