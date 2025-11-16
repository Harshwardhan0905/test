package com.jsp.spring_boot_project.spring_boot_project.Daolayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.AttendeeRepository;

@Repository
public class AttendeeDao {
	
	@Autowired
	private AttendeeRepository attendeeRepository;
	
	//save
	public Attendee saveAttendee(Attendee attendee) {
		return attendeeRepository.save(attendee);
	}
	
	//get all attendee
	public List<Attendee> getAllAttendee() {
		return attendeeRepository.findAll();		
	}
	
	//get attendee by id
	public List<Attendee> getAttendeeById(Integer id) {
		return attendeeRepository.findAttendeeById(id);
	}
	
	//delete
	public void deleteAttendee(Attendee attendee) {
		attendeeRepository.delete(attendee);
	}
	
	//update
	public Attendee updateAttendee(Attendee attendee) {
		return attendeeRepository.save(attendee);
	}
		
	//registration by attendee
	public List<Attendee> getRegistrationByAttendee(Integer attendeeid){
	   return attendeeRepository.findRegistrationByAttendeeId(attendeeid);
	}
		
	//attendee by contact
	public Optional<Attendee> getAttendeeByContact(Long contact){
    	return attendeeRepository.findAttendeeByContact(contact);
   	}

	//pagination and sorting
	public Page<Attendee> getAttendeeByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
        return attendeeRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending()));    
    }

	public Optional<Attendee> findById(Integer id) {
    	return attendeeRepository.findById(id);
	}

}
