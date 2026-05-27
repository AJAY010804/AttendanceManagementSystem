package com.example.ams.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.ams.entity.Attendance;
import com.example.ams.entity.ResponseStructure;
import com.example.ams.exception.AttendanceExceptionHandler;
import com.example.ams.exception.AttendanceNotFoundException;
import com.example.ams.repository.AttendanceRepository;

@Service
public class AttendanceService {

	@Autowired
	private AttendanceRepository attendanceRepository;
	
	// markAttendance API
	public ResponseEntity<ResponseStructure<Attendance>> markAttendance(Attendance attendance) {
		ResponseStructure<Attendance> structure = new ResponseStructure<>();
		structure.setMessage("Attendance Marked Successfully");
		structure.setData(attendanceRepository.save(attendance));
		structure.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<ResponseStructure<Attendance>> (structure, HttpStatus.CREATED);
	}
	
	// updateAttendance API
	public ResponseEntity<ResponseStructure<Attendance>> updateAttendance(Attendance attendance, Integer id){
		
		ResponseStructure<Attendance> structure = new ResponseStructure<>();
		Optional<Attendance> recAttendance = attendanceRepository.findById(id);
		if (recAttendance.isPresent()) {
			
			Attendance existAttendance = recAttendance.get();
			
			existAttendance.setName(attendance.getName());
			existAttendance.setStatus(attendance.getStatus());
			existAttendance.setRemarks(attendance.getRemarks());
			
			Attendance updateAttendance = attendanceRepository.save(existAttendance);
			
			structure.setMessage("Attendance Updated Successfully");
			structure.setData(updateAttendance);
			structure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Attendance>> (structure, HttpStatus.OK);
		}
		throw new AttendanceNotFoundException(id + " Entered Id Is Wrong !");
	}
	
	// findAttendanceRecordsById API
	public ResponseEntity<ResponseStructure<Attendance>> findAttendanceRecordsById(Integer id) {
		
		ResponseStructure<Attendance> structure  = new ResponseStructure<>();
		Optional<Attendance> recAttendance = attendanceRepository.findById(id);
		
		if (recAttendance.isPresent()) {
			
			structure.setMessage("Attendance Records Found");
			structure.setData(recAttendance.get());
			structure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Attendance>>(structure, HttpStatus.OK);
		}
		throw new AttendanceNotFoundException(id + " Attendance records is not found");
		
	}
	
	// viewAttendanceByDate API
	public ResponseEntity<ResponseStructure<List<Attendance>>> viewAttendanceByDate(LocalDate date){
		ResponseStructure<List<Attendance>> structure = new ResponseStructure<>();
		List<Attendance> recAttendance = attendanceRepository.viewAttendanceByDate(date);
		
		if (recAttendance.size()>0) {
			structure.setData(recAttendance);
			structure.setMessage("Attendance found in the date of : " + date);
			structure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<List<Attendance>>> (structure, HttpStatus.OK);
		}
		throw new AttendanceNotFoundException("Attendance not found in the date of : " + date);
	}
	
	// viewAllRecords API
	public ResponseEntity<ResponseStructure<List<Attendance>>> viewAllRecords(){
		
		ResponseStructure<List<Attendance>> structure = new ResponseStructure<>();
		
		List<Attendance> recAttendance = attendanceRepository.findAll();
		
		if (recAttendance.size()>0) {
			structure.setMessage("Attendance Record Found");
			structure.setData(recAttendance);
			structure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<List<Attendance>>> (structure, HttpStatus.OK);
		}
		throw new AttendanceNotFoundException("Attendance is not found");
	}
	
	// deleteRecords API
	public ResponseEntity<ResponseStructure<String>>deleteRecords(Integer id){
		
		ResponseStructure<String> structure = new ResponseStructure<>();
		
		Optional<Attendance> recAttendance = attendanceRepository.findById(id);
		
		if (recAttendance.isPresent()) {
			attendanceRepository.deleteById(id);
			structure.setData("Attendance Deleted Successfully");
			structure.setMessage("Success");
			structure.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<String>> (structure, HttpStatus.OK);
		}
		throw new AttendanceNotFoundException("The given id " + id + " is not present");
	
	}
	
	
} 
