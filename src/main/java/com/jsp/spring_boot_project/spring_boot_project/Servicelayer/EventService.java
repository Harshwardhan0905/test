package com.jsp.spring_boot_project.spring_boot_project.Servicelayer;

import java.util.List;
import java.util.Optional;

import org.hibernate.grammars.hql.HqlParser.IsEmptyPredicateContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.EventDao;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.OrganizerDao;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.VenueDao;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.EventRepository;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.OrganizerRepository;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.RegistrationRepository;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.VenueRepository;


@Service
public class EventService {
	
	@Autowired
	private EventDao eventDao;
	@Autowired
	private OrganizerRepository organizerRepository;
	@Autowired
	private VenueRepository venueRepository;
	@Autowired
	private RegistrationRepository registrationRepository;
	
	//save
	public ResponseEntity<ResponseStructure<Event>> saveEvent(Event event){
		Optional<Venue> opt1=venueRepository.findById(event.getVenue().getId());
		Optional<Organizer> opt2=organizerRepository.findById(event.getOrganizer().getId());
		if(opt1.isPresent()||opt2.isPresent()) {
			event.setVenue(opt1.get());
			event.setOrganizer(opt2.get());
		}
		ResponseStructure<Event> response=new ResponseStructure<Event>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Event data is inserted");
		response.setData(eventDao.saveEvent(event));
		return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.CREATED);		
	}
	
	//update 
	public ResponseEntity<ResponseStructure<Event>> updateEvent(Event event){
		Optional<Event> opt = eventDao.getEventById(event.getId());
		ResponseStructure<Event> response = new ResponseStructure<Event>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Event records are update");
		if (opt.isPresent()) {
			Event saved = eventDao.saveEvent(event);
			response.setData(saved);
			return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.OK);
		}
		return null;
	}
	
	//delete
	public ResponseEntity<ResponseStructure<Event>> deleteEvent(Integer id){
		Optional<Event> opt=eventDao.getEventById(id);
		ResponseStructure<Event> response=new ResponseStructure<>();
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event record is deleted ");
			eventDao.deleteEvent(opt.get());
//			response.setData("Event data is deleted");
			return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.OK);
		}
		return null;
		
	}
	
	//getEventById
	public ResponseEntity<ResponseStructure<Event>> getEventById(Integer id){
        ResponseStructure<Event> response=new ResponseStructure<Event>();
        Optional<Event> opt=eventDao.getEventById(id);
        if(opt.isPresent())
        {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event record saved");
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
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setMessage("Event details are");
		response.setData(li);
		if(li.isEmpty()) {
			return null;
		}
		return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.FOUND);
	}
	
	//get attendee by event id
	public ResponseEntity<ResponseStructure<List<Event>>> getAttendeeByEventId(Integer id){
		ResponseStructure<List<Event>> response=new ResponseStructure<List<Event>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Event record saved");
		response.setData(eventDao.getAttendeeByEventId(id));
		return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
	}
	
	//get event by organizer id
	public ResponseEntity<ResponseStructure<List<Event>>> getEventByOrganizerId(Integer id){
		ResponseStructure<List<Event>> response=new ResponseStructure<List<Event>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Event record saved");
		response.setData(eventDao.getEventByOrganizerId(id));
		return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
	}
		
	//pagination and sorting
	public ResponseEntity<ResponseStructure<Page<Event>>> getEventByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
		Page<Event> page= eventDao.getEventByPaginationAndSorting(pageNumber, pageSize, field);
		ResponseStructure<Page<Event>> response=new ResponseStructure<Page<Event>>();
		if(!page.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event details");
			response.setData(page);
			return new ResponseEntity<ResponseStructure<Page<Event>>>(response,HttpStatus.OK);
		}
		throw new NoRecordFoundException("No record is present");
		}
			
}
