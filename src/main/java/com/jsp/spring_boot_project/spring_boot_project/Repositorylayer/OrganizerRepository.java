package com.jsp.spring_boot_project.spring_boot_project.Repositorylayer;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Event;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;

public interface OrganizerRepository extends JpaRepository<Organizer, Integer> {
	//fetch OrganizerById
	Optional<Organizer> findOrganizerById(Integer id);
			
	//fetch OrganizerByName
	List<Organizer> findOrganizerByName(String name);
			
	//fetch OrganizerByEmail
	Optional<Organizer> findOrganizerByEmail(String email);
			
	//fetch OrganizerByOrganization
	Optional<Organizer> findOrganizerByOrganization(String organization);
	
    

}
