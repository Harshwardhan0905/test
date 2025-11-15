package com.jsp.spring_boot_project.spring_boot_project.Repositorylayer;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Registration;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;

public interface AttendeeRepository extends JpaRepository<Attendee, Integer> {
	
	// fetch AttendeeById
	List<Attendee> findAttendeeById(Integer id);
			
	//fetch AttendeeByName
	List<Attendee> findAttendeeByName(String name);
			
	//fetch AttendeeByEmail
	List<Attendee> findAttendeeByEmail(String email);
	
	//get registration by attendee
	@Query("select r from Registration r where r.attendee.id=:attendeeid")
	List<Attendee> findRegistrationByAttendeeId(Integer attendeeid);
	
	//fetch AttendeeByContact
	@Query("select a from Attendee a where a.contact=:contact")
	Optional<Attendee> findAttendeeByContact(Long contact);



	
	
	
	
	

}
