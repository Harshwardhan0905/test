package com.jsp.spring_boot_project.spring_boot_project.Repositorylayer;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;

public interface VenueRepository extends JpaRepository<Venue, Integer> {
			
		//fetch VenueByName
		List<Venue> findVenueByName(String name);
			
		//fetch VenueByCapacity
		List<Venue> findVenueByCapacity(Integer capacity);
		
		//get venue by location
		@Query("select v from Venue v where v.location=:location")
		List<Venue> findVenueByLocation(String location);
		
		// fetch event by venue id
		@Query("select v.events from Venue v where v.id=?1")
		List<Event> findEventByVenueId(Integer venueid);


		
}