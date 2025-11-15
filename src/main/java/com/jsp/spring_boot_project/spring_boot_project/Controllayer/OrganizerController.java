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
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.OrganizerRepository;
import com.jsp.spring_boot_project.spring_boot_project.Servicelayer.OrganizerService;

@RestController
@RequestMapping("/jsp/Organizer")
public class OrganizerController {
	
	@Autowired
	private OrganizerRepository organizerRepository;
	@Autowired
	private OrganizerService organizerService;
	
	@PostMapping()
	public ResponseEntity<Organizer> saveOrganizer(@RequestBody Organizer organizer) {
		organizerRepository.save(organizer);
		return new ResponseEntity<Organizer>(organizerRepository.save(organizer),HttpStatus.CREATED );	
	}
	
	@GetMapping()
	public ResponseEntity<ResponseStructure<List<Organizer>>> getAllOrganizer(){
		return organizerService.getAllOrganizer();
	}
	
	@GetMapping("/{id}")
	public Optional getOrganizerById(@PathVariable Integer id){
		return organizerRepository.findOrganizerById(id);		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Organizer>> updateOrganizer(@RequestBody Organizer organizer){
		return organizerService.updateOrganizer(organizer);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Organizer>> deleteOrganizer(@PathVariable Integer id){
		return organizerService.deleteOrganizer(id);
	}
	
	@GetMapping("/pages/{pageNumber}/{pageSize}")
	public ResponseEntity<ResponseStructure<Page<Organizer>>> getOrganizerByPaginationAndSorting(@PathVariable  Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		return organizerService.getOrganizerByPaginationAndSorting(pageNumber, pageSize, field);
	}


}