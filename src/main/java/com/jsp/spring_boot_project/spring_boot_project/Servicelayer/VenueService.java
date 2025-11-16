package com.jsp.spring_boot_project.spring_boot_project.Servicelayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.VenueDao;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;

@Service
public class VenueService {
	
	@Autowired
	private VenueDao venueDao;
	
	//save
	public ResponseEntity<ResponseStructure<Venue>>saveVenue(Venue venue){
		ResponseStructure<Venue> response=new ResponseStructure<Venue>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Venue saved");
		response.setData(venueDao.saveVenue(venue));
		return new ResponseEntity<ResponseStructure<Venue>>(response, HttpStatus.CREATED);
				
		}
	
		//getVenueById
		public ResponseEntity<ResponseStructure<Venue>> getVenueById(Integer id){
			ResponseStructure<Venue> response=new ResponseStructure<Venue>();
			Optional<Venue>opt=venueDao.getVenueById(id);
			if(opt.isPresent()) {
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Venue record saved");
				response.setData(opt.get());
				return new ResponseEntity<ResponseStructure<Venue>>(response,HttpStatus.OK);
			}
			else {
				throw new IdNotFoundException("id is not present");
			}
		}
		     		
		//update 
		public ResponseEntity<ResponseStructure<Venue>> updateVenue(Venue venue) {
			ResponseStructure<Venue> response = new ResponseStructure<Venue>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Venue records are update");
			response.setData(venueDao.updateVenue(venue));
			
			return new ResponseEntity<ResponseStructure<Venue>>(response,HttpStatus.OK);

			
			}
		
		//delete
		public ResponseEntity<ResponseStructure<Venue>> deleteVenue(Integer id){
	    	Optional<Venue> opt=venueDao.getVenueById(id);
			ResponseStructure<Venue> response=new ResponseStructure<Venue>();
			if (opt.isPresent()) {
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Venue record is deleted ");
				venueDao.deleteVenue(opt.get());
				return new ResponseEntity<ResponseStructure<Venue>>(response, HttpStatus.OK);
				}
			else
			{
				throw new IdNotFoundException("Record cannot be deleted");
			}
				}
		
		//getVenueByLocation
				public ResponseEntity<ResponseStructure<List<Venue>>> getVenueByLocation(String location){
					List<Venue>list=venueDao.getVenueByLocation(location);
			        ResponseStructure<List<Venue>> response=new ResponseStructure<List<Venue>>();
			        if(!list.isEmpty()) {
					response.setStatusCode(HttpStatus.OK.value());
					response.setMessage("Venue details are="+location);
					response.setData(venueDao.getVenueByLocation(location));
					return new ResponseEntity<ResponseStructure<List<Venue>>>(response,HttpStatus.OK);
			        }
			        else {
			        	throw new IdNotFoundException("no data to show");
			        }
				}
				
		//getEventByVenueId
		public ResponseEntity<ResponseStructure<List<Event>>> getEventByVenueId(Integer id){
			List<Event> events = venueDao.getEventByVenueId(id);
	        ResponseStructure<List<Event>> response=new ResponseStructure<List<Event>>();
	        if(!events.isEmpty()) {
	        response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Event is found by venue id");
			response.setData(events);
			return new ResponseEntity<ResponseStructure<List<Event>>>(response,HttpStatus.OK);
			}else
				throw new IdNotFoundException("no event data to show by venue id");
		}

		//pagination and sorting
		public ResponseEntity<ResponseStructure<Page<Venue>>> getVenueByPaginationAndSorting(Integer pageNumber,
				Integer pageSize,String field) {
			Page<Venue> page=venueDao.getVenueByPaginationAndSorting(pageNumber, pageSize, field);
			ResponseStructure<Page<Venue>> response=new ResponseStructure<Page<Venue>>();
			if(!page.isEmpty()) {
				response.setMessage("Data are orderd based on :"+field);
				response.setData(page);
				return new ResponseEntity<ResponseStructure<Page<Venue>>>(response,HttpStatus.OK);}
			else {
			 throw new NoRecordFoundException("No Record found");
			 }
		}

}
