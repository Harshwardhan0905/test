package com.jsp.spring_boot_project.spring_boot_project.Repositorylayer;
	import java.time.LocalDate;
import java.util.List;
	import java.util.Optional;
	import org.springframework.data.jpa.repository.JpaRepository;
	import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Attendee;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Registration;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;

public interface EventRepository extends JpaRepository<Event, Integer> {

	List<Event> findEventById(Integer id);
		
		//fetch eventByTitle
		List<Event> findEventByTitle(String title);
		
		//fetch eventByEventDate
		List<Event> findEventByEventDate(LocalDate eventDate);
		
		//fetch eventByDescription
		List<Event> findEventByDescription(String description);
		
		//get attendee by event id
		@Query("select r.attendee from Registration r where r.event.id=:eventid")
		List<Attendee> findAttendeeByEventId(Integer eventid);
		
		//get event by organizer id
		@Query("select e from Event e where e.organizer.id=:organizerId")
		List<Event> findEventByOrganizerId(Integer organizerid);
		
		
		
			
}
