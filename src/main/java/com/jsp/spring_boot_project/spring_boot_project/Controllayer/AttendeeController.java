package com.jsp.spring_boot_project.spring_boot_project.Controllayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.AttendeeRepository;
import com.jsp.spring_boot_project.spring_boot_project.Servicelayer.AttendeeService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/jsp/Attendee")
public class AttendeeController {
	
	
	@Autowired
	private AttendeeService attendeeService;
	
	@PostMapping()
	public ResponseEntity<ResponseStructure<Attendee>> saveAttendee(@RequestBody Attendee attendee) {
		return attendeeService.saveAttendee(attendee);
			
	}
	
	@GetMapping()
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAllAttendee(){
		return attendeeService.getAllAttendee();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeById(@PathVariable Integer id){
		return attendeeService.getAttendeeById(id);		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<List<Attendee>>> updateAttendee(@RequestBody Attendee attendee){
		return attendeeService.updateAttendee(attendee);	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteAttendee(@PathVariable Integer id){
		return attendeeService.deleteAttendee(id);
	}
	
	@GetMapping("/attendee/{attendee}")
	public ResponseEntity<ResponseStructure<List<Attendee>>> getRegistrationByAttendee (@PathVariable int attendeeid, Integer id){
		return attendeeService.getRegistrationByAttendee(id);
	}
	
	@GetMapping("/contact/{contact}")
	public ResponseEntity<ResponseStructure<Attendee>> getAttendeByContact(@PathVariable Long contact) {
		return attendeeService.getAttendeeByContact(contact);
	}
	
	@GetMapping("/pages/{pageNumber}/{pageSize}")
	public ResponseEntity<ResponseStructure<Page<Attendee>>> getAttendeeByPaginationAndSorting(@PathVariable Integer pageNumber,
			@PathVariable Integer pageSize,@PathVariable String field) {
		return attendeeService.getAttendeeByPaginationAndSorting(pageNumber, pageSize, field);
	}

}
