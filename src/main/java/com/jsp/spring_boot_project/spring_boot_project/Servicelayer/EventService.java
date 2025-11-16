package com.jsp.spring_boot_project.spring_boot_project.Servicelayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.EventDao;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.OrganizerRepository;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.VenueRepository;


@Service
public class EventService {

	@Autowired
	private EventDao eventDao;
	@Autowired
	private OrganizerRepository organizerRepository;
	@Autowired
	private VenueRepository venueRepository;
	
	//save
	public ResponseEntity<ResponseStructure<Event>> saveEvent(Event event){
		if (event.getVenue() != null && event.getVenue().getId() != null &&
			event.getOrganizer() != null && event.getOrganizer().getId() != null) {
			Optional<Venue> opt1=venueRepository.findById(event.getVenue().getId());
			Optional<Organizer> opt2=organizerRepository.findById(event.getOrganizer().getId());
			if(opt1.isPresent() && opt2.isPresent()) {
				event.setVenue(opt1.get());
				event.setOrganizer(opt2.get());
			} else {
				throw new IdNotFoundException("Venue or Organizer not found for the given IDs");
			}
		} else {
			throw new IdNotFoundException("Venue and Organizer with valid IDs are required in the event request");
		}
		ResponseStructure<Event> response=new ResponseStructure<Event>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Event saved");
		response.setData(eventDao.saveEvent(event));
		return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.CREATED);
	}
	
	//update
	public ResponseEntity<ResponseStructure<Event>> updateEvent(Event event){
		Optional<Event> opt = eventDao.getEventById(event.getId());
		if (opt.isPresent()) {
			if (event.getVenue() != null && event.getVenue().getId() != null &&
				event.getOrganizer() != null && event.getOrganizer().getId() != null) {
				Optional<Venue> opt1 = venueRepository.findById(event.getVenue().getId());
				Optional<Organizer> opt2 = organizerRepository.findById(event.getOrganizer().getId());
				if (opt1.isPresent() && opt2.isPresent()) {
					event.setVenue(opt1.get());
					event.setOrganizer(opt2.get());
				} else {
					throw new IdNotFoundException("Venue or Organizer not found");
				}
			} else {
				// Preserve existing associations if not provided
				Event existing = opt.get();
				if (event.getVenue() == null) {
					event.setVenue(existing.getVenue());
				}
				if (event.getOrganizer() == null) {
					event.setOrganizer(existing.getOrganizer());
				}
				// If id is null, throw error, but for now, assume provided
			}
			ResponseStructure<Event> response = new ResponseStructure<Event>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event records are updated");
			Event saved = eventDao.saveEvent(event);
			response.setData(saved);
			return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("Event not found for update");
	}
	
	//delete
	public ResponseEntity<ResponseStructure<Event>> deleteEvent(Integer id){
		Optional<Event> opt=eventDao.getEventById(id);
		if (opt.isPresent()) {
			eventDao.deleteEvent(opt.get());
			ResponseStructure<Event> response=new ResponseStructure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event record is deleted");
			return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.OK);
		}
		throw new IdNotFoundException("Event not found for deletion");
	}
	
	//getEventById
	public ResponseEntity<ResponseStructure<Event>> getEventById(Integer id){
        ResponseStructure<Event> response=new ResponseStructure<Event>();
        Optional<Event> opt=eventDao.getEventById(id);
        if(opt.isPresent())
        {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event retrieved successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Event>>(response,HttpStatus.OK);
        }
        else {
        	throw new IdNotFoundException("id not found");
        }
	}
	
	//getAllEvents
	public ResponseEntity<ResponseStructure<List<Event>>> getAllEvent() {
		List<Event> li = eventDao.getAllEvent();
		ResponseStructure<List<Event>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Event details retrieved");
		response.setData(li);
		return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
	}
	
	//get attendee by event id
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByEventId(Integer id){
		List<Attendee> attendees = eventDao.getAttendeeByEventId(id);
		ResponseStructure<List<Attendee>> response=new ResponseStructure<List<Attendee>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Attendees for the event retrieved");
		response.setData(attendees);
		return new ResponseEntity<ResponseStructure<List<Attendee>>>(response, HttpStatus.OK);
	}
	
	//get event by organizer id
	public ResponseEntity<ResponseStructure<List<Event>>> getEventByOrganizerId(Integer id){
		List<Event> events = eventDao.getEventByOrganizerId(id);
		ResponseStructure<List<Event>> response=new ResponseStructure<List<Event>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Events for the organizer retrieved");
		response.setData(events);
		return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
	}
		
	//pagination and sorting
	public ResponseEntity<ResponseStructure<Page<Event>>> getEventByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
		Page<Event> page= eventDao.getEventByPaginationAndSorting(pageNumber, pageSize, field);
		ResponseStructure<Page<Event>> response=new ResponseStructure<Page<Event>>();
		if(!page.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event details retrieved with pagination");
			response.setData(page);
			return new ResponseEntity<ResponseStructure<Page<Event>>>(response, HttpStatus.OK);
		}else {
		throw new NoRecordFoundException("No record is present");
		}
	}
			
}