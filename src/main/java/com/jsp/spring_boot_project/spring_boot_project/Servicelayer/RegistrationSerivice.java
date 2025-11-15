package com.jsp.spring_boot_project.spring_boot_project.Servicelayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.RegistrationDao;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Registration;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.AttendeeRepository;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.EventRepository;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.RegistrationRepository;

@Service
public class RegistrationSerivice {
	
	@Autowired
	private RegistrationDao registrationDao;
	@Autowired
	private AttendeeRepository attendeeRepository;
	@Autowired
	private EventRepository eventRepository;
	@Autowired
	private RegistrationRepository registrationRepository;
	
	//save
	public ResponseEntity<ResponseStructure<Registration>> saveRegistration(Registration registration){
		Optional<Attendee> opt1 = attendeeRepository.findById(registration.getAttendee().getId());
		Optional<Event> opt2 = eventRepository.findById(registration.getEvent().getId());
		if (opt1.isPresent() && opt2.isPresent()) {
			registration.setEvent(opt2.get());
			registration.setAttendee(opt1.get());
		}
	   ResponseStructure<Registration> response=new ResponseStructure<Registration>();
	   response.setStatusCode(HttpStatus.CREATED.value());
	   response.setMessage("Registration saved");
	   response.setData(registrationDao.saveRegistration(registration));
	   return new ResponseEntity<ResponseStructure<Registration>>(response, HttpStatus.CREATED);
				
	
	}	
	//getAllRegistration
	public ResponseEntity<ResponseStructure<List<Registration>>> getAllRegistration() {
	List<Registration> li = registrationDao.getAllRegistration();
	ResponseStructure<List<Registration>> response = new ResponseStructure<>();
	response.setStatusCode(HttpStatus.FOUND.value());
	response.setMessage("Registration details are");
	response.setData(li);
	if(li.isEmpty()) {
		return null;
	}
	return new ResponseEntity<ResponseStructure<List<Registration>>>(response, HttpStatus.FOUND);
	
	}
	
	//getRegistrationById
	public ResponseEntity<ResponseStructure<Registration>> getRegistrationById(Integer id){
		ResponseStructure<Registration> response=new ResponseStructure<Registration>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Registration record saved");
		response.setData(registrationDao.getRegistrationById(id).get());
		return new ResponseEntity<ResponseStructure<Registration>>(response,HttpStatus.OK);
		
		}
	
	//delete
		public ResponseEntity<ResponseStructure<String>> deleteRegistration(Integer id) {
			Optional<Registration> opt=registrationDao.getRegistrationById(id);
		    ResponseStructure<String> response=new ResponseStructure<>();
			if (opt.isPresent()) {
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Registration record is deleted ");
				registrationDao.deleteRegistration(opt.get());
				response.setData("Event data is deleted");
				return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
				}
				return null;
				}
		
		//getRegistrationByEventId
		public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationByEventId(Integer id) {
			ResponseStructure<List<Registration>> response=new ResponseStructure<List<Registration>>();
			List<Registration> li= registrationDao.getRegistrationByEventId(id);
			if (!li.isEmpty()) {
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Registration details is based on the event id:" + id);
				response.setData(li);
				return new ResponseEntity<ResponseStructure<List<Registration>>>(response,HttpStatus.OK);
			}
			else
			{
				throw new IdNotFoundException("Registration is not done by the event Id:" + id);
			}
		}


		//getRegistrationByAttendeeId
		public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationByAttendeeId(Integer id) {
			ResponseStructure<List<Registration>>response=new ResponseStructure<List<Registration>>();
			List<Registration> registrations = registrationDao.getRegistrationByAttendeeId(id);
			if (!registrations.isEmpty()) {
				response.setMessage("Registration details is based on the attendee id:" + id);
				response.setData(registrations);
				return new ResponseEntity<ResponseStructure<List<Registration>>>(response, HttpStatus.OK);
			}
			throw new IdNotFoundException("Registration is not done by the attendee Id:" + id);
		}


}
