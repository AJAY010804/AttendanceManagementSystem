package com.example.ams.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.ams.entity.Attendance;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Integer>{
	@Query("select a from Attendance a where a.date=:date")
	public List<Attendance> viewAttendanceByDate(LocalDate date);
	
}
