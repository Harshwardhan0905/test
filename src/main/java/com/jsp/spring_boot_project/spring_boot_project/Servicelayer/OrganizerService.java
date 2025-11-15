package com.jsp.spring_boot_project.spring_boot_project.Servicelayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.spring_boot_project.spring_boot_project.DTOlayer.ResponseStructure;
import com.jsp.spring_boot_project.spring_boot_project.Daolayer.OrganizerDao;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Organizer;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;

@Service
public class OrganizerService {
	
	@Autowired
	private OrganizerDao organizerDao;
	
	//save
		public ResponseEntity<ResponseStructure<Organizer>>saveOrganizer(Organizer organizer){
			ResponseStructure<Organizer> response=new ResponseStructure<Organizer>();
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Organizer saved");
			response.setData(organizerDao.saveOrganizer(organizer));
			return new ResponseEntity<ResponseStructure<Organizer>>(response, HttpStatus.CREATED);
			
		}
		
		//update 
		public ResponseEntity<ResponseStructure<Organizer>> updateOrganizer(Organizer organizer) {
//			Optional<Organizer> opt = organizerDao.findById(organizer.getId());
			ResponseStructure<Organizer> response = new ResponseStructure<Organizer>();
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Organizer records are update");
			response.setData(organizerDao.updateOrganizer(organizer));
//			if (opt.isPresent()) {
//				Organizer saved = organizerDao.saveOrganizer(organizer);
//				response.setData(saved);
//			}
//			return null;
			return new ResponseEntity<ResponseStructure<Organizer>>(response, HttpStatus.FOUND);
		}
		
		//delete
		public ResponseEntity<ResponseStructure<Organizer>> deleteOrganizer(Integer id){
			Optional<Organizer> opt= organizerDao.getOrganizerById(id);
			ResponseStructure<Organizer> response=new ResponseStructure<Organizer>();
			if (opt.isPresent()) {
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Organizer record is deleted ");
				organizerDao.deleteOrganizer(opt.get());
				return new ResponseEntity<ResponseStructure<Organizer>>(response, HttpStatus.OK);
			}
			else
			{
				throw new IdNotFoundException("Record cannot be deleted");
			}
		}
		
		//getAllOrganizer
		public ResponseEntity<ResponseStructure<List<Organizer>>> getAllOrganizer(){
			List<Organizer> list=organizerDao.getAllOrganizer();
			ResponseStructure<List<Organizer>> response=new ResponseStructure<List<Organizer>>();
			if(!list.isEmpty()) {
				response.setMessage("Data found:");
			    response.setData(list);
			    return new ResponseEntity<ResponseStructure<List<Organizer>>>(response,HttpStatus.OK);}
			throw new NoRecordFoundException("No  record found in the database");
		}
		
		//getOrganizerById
		public ResponseEntity<ResponseStructure<Optional<Organizer>>> getOranizerById(Integer id){
			Optional<Organizer> opt=organizerDao.getOrganizerById(id);
			ResponseStructure<Optional<Organizer>> response=new ResponseStructure<Optional<Organizer>>();
			if(opt.isPresent()) {
				response.setMessage("Organzier based on the id: "+id);
	            response.setData(opt);
	            return new ResponseEntity<ResponseStructure<Optional<Organizer>>>(response,HttpStatus.FOUND);}
			throw new  IdNotFoundException("No  record found based on the id: "+id);
		}

		public ResponseEntity<ResponseStructure<Page<Organizer>>> getOrganizerByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
			Page<Organizer> page=organizerDao.getOrganizerByPaginationAndSorting(pageNumber, pageSize, field);
			ResponseStructure<Page<Organizer>> response=new ResponseStructure<Page<Organizer>>();
			if(!page.isEmpty()) {
				response.setMessage("Data are orderd based on :"+field);
				response.setData(page);
				return new ResponseEntity<ResponseStructure<Page<Organizer>>>(response,HttpStatus.OK);}
			else {
			 throw new NoRecordFoundException("No Record found");}
		}


}
