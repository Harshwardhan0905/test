package com.jsp.spring_boot_project.spring_boot_project.Servicelayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.AttendeeDao;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;

@Service
public class AttendeeService {
	
	@Autowired
	private AttendeeDao attendeeDao;
	
	//save
		public ResponseEntity<ResponseStructure<Attendee>>saveAttendee(Attendee attendee){
			ResponseStructure<Attendee> response=new ResponseStructure<Attendee>();
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Attendee saved");
			response.setData(attendeeDao.saveAttendee(attendee));
			return new ResponseEntity<ResponseStructure<Attendee>>(response, HttpStatus.CREATED);
					
			}
		
		//getAllAttendee
		public ResponseEntity<ResponseStructure<List<Attendee>>> getAllAttendee() { 
			List<Attendee> li = attendeeDao.getAllAttendee();
			ResponseStructure<List<Attendee>> response = new ResponseStructure<>();
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Attendee details are");
			response.setData(li);
			if(li.isEmpty()) {
				return null;
			}
			return new ResponseEntity<ResponseStructure<List<Attendee>>>(response, HttpStatus.FOUND);
		}
		
		//getAttendeeById
		public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeById(Integer id){
	        ResponseStructure<List<Attendee>> response=new ResponseStructure<List<Attendee>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Attendee record saved");
			response.setData(attendeeDao.getAttendeeById(id));
			return new ResponseEntity<ResponseStructure<List<Attendee>>>(response,HttpStatus.OK);
		}
		
		//update 
		public ResponseEntity<ResponseStructure<List<Attendee>>> updateAttendee(Attendee attendee) {
			List<Attendee> li = attendeeDao.getAttendeeById(attendee.getId());
			ResponseStructure<List<Attendee>> response = new ResponseStructure<List<Attendee>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Attendee records are update");
			if (li.size()>0) {
				Attendee saved = attendeeDao.saveAttendee(attendee);
				response.setData(li);
				return new ResponseEntity<ResponseStructure<List<Attendee>>>(response, HttpStatus.CREATED);
			}
			return null;
		}
		
		//delete
		public ResponseEntity<ResponseStructure<String>> deleteAttendee(Integer id) {
			Optional<Attendee> opt=attendeeDao.findById(id);
			ResponseStructure<String> response=new ResponseStructure<>();
			if (opt.isPresent()) {
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Attendee record is deleted ");
				attendeeDao.deleteAttendee(opt.get());
				response.setData("Attendee data is deleted");
				return new ResponseEntity<>(response, HttpStatus.OK);
			}
			throw new NoRecordFoundException("No id found");
			
		}
		
		//getRegistrationByAttendee
		public ResponseEntity<ResponseStructure<List<Attendee>>> getRegistrationByAttendee(Integer id){
			ResponseStructure<List<Attendee>> response=new ResponseStructure<List<Attendee>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Attendee details");
			response.setData(attendeeDao.getRegistrationByAttendee(id));
			return new ResponseEntity<ResponseStructure<List<Attendee>>>(response,HttpStatus.OK);
			
			}
		
		//getAttendeeByContact
		public ResponseEntity<ResponseStructure<Attendee>> getAttendeeByContact(Long contact){
			Optional<Attendee> opt=attendeeDao.getAttendeeByContact(contact);
			ResponseStructure<Attendee> response=new ResponseStructure<Attendee>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Attendee details are"+contact);
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Attendee>>(response,HttpStatus.OK);
			
			}

		//pagination and sorting
		public ResponseEntity<ResponseStructure<Page<Attendee>>> getAttendeeByPaginationAndSorting(Integer pageNumber,Integer pagesize,String field){
			Page<Attendee> page=attendeeDao.getAttendeeByPaginationAndSorting(pageNumber, pagesize, field);
			ResponseStructure<Page<Attendee>> response=new ResponseStructure<>();
			if(!page.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Attendee records are:"+field);
			response.setData(page);
		return new ResponseEntity<ResponseStructure<Page<Attendee>>>(response,HttpStatus.OK);	
		}
			throw new IdNotFoundException("No data found");
		}


}
