package com.jsp.spring_boot_project.spring_boot_project.Controllayer;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Registration;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.EventRepository;
import com.jsp.spring_boot_project.spring_boot_project.Servicelayer.EventService;


@RestController
@RequestMapping("/jsp/Event")
public class EventContoller {
	
	@Autowired
	private EventRepository eventRepository;
	@Autowired 
	private EventService eventService;
	
	@PostMapping()
	public ResponseEntity<ResponseStructure<Event>> saveEvent(@RequestBody Event event) {
		return eventService.saveEvent(event);	
	}

	@GetMapping()
	public ResponseEntity<ResponseStructure<List<Event>>> getAllEvents(){
		return eventService.getAllEvent();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Event>> getEventById(@PathVariable Integer id){
		return eventService.getEventById(id);		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Event>> updateEvent(@RequestBody Event events){
		return eventService.updateEvent(events);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Event>> deleteEvent(@PathVariable Integer id){
		return eventService.deleteEvent(id);
	}
	
	@GetMapping("/eventid/{eventid}")
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByEventId(@PathVariable Integer id){
		return eventService.getAttendeeByEventId(id);
	}
	
	@GetMapping("/organizerid/{organizerid}")
	public ResponseEntity<ResponseStructure<List<Event>>> getEventByOrganizerId(@PathVariable Integer organizerid){
		return eventService.getEventByOrganizerId(organizerid);
	}
	
	@GetMapping("/pages/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Event>>> getEventByPaginationAndSorting(@PathVariable Integer pageNumber, @PathVariable Integer pageSize,@PathVariable String field) {
		return eventService.getEventByPaginationAndSorting(pageNumber, pageSize,field);
	}
	
}