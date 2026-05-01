package com.example.demo.repository;

import com.example.demo.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByScheduledDateOrderByStartTimeAsc(LocalDate date);
    List<Schedule> findAllByOrderByScheduledDateAscStartTimeAsc();
}
