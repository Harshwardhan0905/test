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
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.EventRepository;

@Repository
public class EventDao {
	
	@Autowired
	private EventRepository eventRepository;

    //save
	public Event saveEvent(Event event) {
		return eventRepository.save(event);
	}
    
	//delete
	public void deleteEvent(Event event) {
		eventRepository.delete(event);
	}

     //find by id
	public Optional<Event> getEventById(Integer id) {
		return eventRepository.findById(id);
	}

	//get all event
	public List<Event> getAllEvent() {
		return eventRepository.findAll();		
	}

	public List<Event> getEventByOrganizerId(Integer id) {
		return eventRepository.findEventByOrganizerId(id);
	}

	public List<Attendee> getAttendeeByEventId(Integer id) {
		return eventRepository.findAttendeeByEventId(id);
	}
	
	//update
	public Event updateEvent(Event event) {
		return eventRepository.save(event);
	}
		
	//pagination and sorting
	public Page<Event> getEventByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
       return eventRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending()));   
    }



}
