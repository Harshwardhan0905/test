package com.jsp.spring_boot_project.spring_boot_project.Controllayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Registration;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.RegistrationRepository;
import com.jsp.spring_boot_project.spring_boot_project.Servicelayer.RegistrationSerivice;

@RestController
@RequestMapping("/jsp/Registration")
public class RegistrationController {
	
	
	@Autowired 
	private RegistrationSerivice registrationService;
	
	@PostMapping()
	public ResponseEntity<Registration> saveRegistration(@RequestBody Registration registration){
		registrationService.saveRegistration(registration);
		return new ResponseEntity<Registration>(HttpStatus.CREATED);
	}
	
	@GetMapping()
	public ResponseEntity<ResponseStructure<List<Registration>>> getAllRegistration(){
		return registrationService.getAllRegistration();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Registration>> getRegistrationById(@PathVariable Integer id){
		return registrationService.getRegistrationById(id);		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteRegistration(@PathVariable Integer id) {
		return registrationService.deleteRegistration(id);
	}
	
	@GetMapping("/event/{id}")
	public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationByEventId(@PathVariable Integer id){
		return registrationService.getRegistrationByEventId(id);
	}
	
	@GetMapping("/attendee/{id}")
	public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationByAttendeeId(@PathVariable Integer id){
		return registrationService.getRegistrationByAttendeeId(id);
	}

	

}
