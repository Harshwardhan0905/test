package com.jsp.spring_boot_project.spring_boot_project.Repositorylayer;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Integer> {
	
		
		//getRegistrationByEventId
		@Query("select r from Registration r where r.event.id = ?1")
		List<Registration> getRegistrationByEventId(Integer id); 
		
//		//getRegistrationByAttendeeId
		@Query("select r from Registration r where r.attendee.id = ?1")
		List<Registration> getRegistrationByAttendeeId(Integer id);
		
}
