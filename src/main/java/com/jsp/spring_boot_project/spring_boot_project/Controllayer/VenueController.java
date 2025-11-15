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
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.VenueRepository;
import com.jsp.spring_boot_project.spring_boot_project.Servicelayer.VenueService;

@RestController
@RequestMapping("/jsp/Venue")
public class VenueController {
	
	@Autowired
	private VenueService venueService;
	
	@PostMapping()
	public ResponseEntity<ResponseStructure<Venue>> saveVenue(@RequestBody Venue venue){
		venueService.saveVenue(venue);
		return venueService.saveVenue(venue);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Venue>> getVenueById(@PathVariable Integer id){
		return venueService.getVenueById(id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Venue>> updateVenue(@RequestBody Venue venue){
		return venueService.updateVenue(venue);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Venue>> deleteVenue(@PathVariable Integer id){
		return venueService.deleteVenue(id);
	}
	
	@GetMapping("/venueid/{venueid}")
	public ResponseEntity<ResponseStructure<List<Event>>> getEventByVenueId(@PathVariable Integer id){
		return venueService.getEventByVenueId(id);
	}
	
	@GetMapping("/location/{location}")
	public ResponseEntity<ResponseStructure<List<Venue>>> getVenueByLocation(@PathVariable String location){
		return venueService.getVenueByLocation(location);
	}
	
	@GetMapping("/pages/{pageNumber}/{pageSize}")
	public ResponseEntity<ResponseStructure<Page<Venue>>> getVenueByPaginationAndSorting(@PathVariable Integer pageNumber,
			@PathVariable Integer pageSize, @PathVariable String field) {
		return venueService.getVenueByPaginationAndSorting(pageNumber, pageSize,field);
	}





}
