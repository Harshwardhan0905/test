package com.jsp.spring_boot_project.spring_boot_project.Daolayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.VenueRepository;

//import jdk.jfr.Event;

@Repository
public class VenueDao {
	
	@Autowired
	private VenueRepository venueRepository;
	
	public Venue saveVenue(Venue venue) {
		return venueRepository.save(venue);
	}
	
	public Optional<Venue> getVenueById(Integer id) {
		return venueRepository.findById(id);
	}
	
	public void deleteVenue(Venue venue) {
	 venueRepository.delete(venue);		
	}

	public Venue updateVenue(Venue venue) {
		return venueRepository.save(venue);
	}
	
	public List<Event> getEventByVenueId(Integer id){
		return venueRepository.findEventByVenueId(id);
	}
	
	public List<Venue> getVenueByLocation( String location){
		return venueRepository.findVenueByLocation(location);
	}
	
	//pagination and sorting
			public Page<Venue> getVenueByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
		        return venueRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending())); 
		    }

	
}