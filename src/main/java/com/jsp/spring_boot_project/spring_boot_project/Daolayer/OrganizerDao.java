package com.jsp.spring_boot_project.spring_boot_project.Daolayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.OrganizerRepository;

@Repository
public class OrganizerDao {
	
	@Autowired
	private OrganizerRepository organizerRepository;
	
	public Organizer saveOrganizer(Organizer organizer) {
		return organizerRepository.save(organizer);
	}
	
	public List<Organizer> getAllOrganizer(){
		return organizerRepository.findAll();
	}
	
	public Optional getOrganizerById(Integer id) {
		return organizerRepository.findOrganizerById(id);
	}
	
	public Organizer updateOrganizer(Organizer organizer) {		
		return organizerRepository.save(organizer);
	}
	
	public void deleteOrganizer(Organizer organizer) {		
		organizerRepository.delete(organizer);		
	}

	public Page<Organizer> getOrganizerByPaginationAndSorting(Integer pageno,Integer pagesize,String field){
        Page<Organizer> li=organizerRepository.findAll(PageRequest.of(pageno, pagesize,Sort.by(field).ascending()));
        if(!li.isEmpty())
            return li;
        throw new NoRecordFoundException(" No records available in database table");    
    }

}
