package com.jsp.spring_boot_project.spring_boot_project.Daolayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import com.jsp.spring_boot_project.spring_boot_project.Entity.Registration;
import com.jsp.spring_boot_project.spring_boot_project.Entity.Venue;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.IdNotFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Exceptionlayer.NoRecordFoundException;
import com.jsp.spring_boot_project.spring_boot_project.Repositorylayer.RegistrationRepository;

@Repository
public class RegistrationDao {
	
	@Autowired
	private RegistrationRepository registrationRepository;
	
	public Registration saveRegistration(Registration registration) {
		return registrationRepository.save(registration);
	}
	
	public List<Registration> getAllRegistration(){
		return registrationRepository.findAll();
	}
	
	public Optional<Registration> getRegistrationById(Integer id) {
		return registrationRepository.findById(id);
	}
	
	public void deleteRegistration(Registration registration) {
		 registrationRepository.delete(registration);			
		}

		
		public List<Registration> getRegistrationByEventId(Integer id) {
			return registrationRepository.getRegistrationByEventId(id);
		}

		public List<Registration> getRegistrationByAttendeeId(Integer id) {
			return registrationRepository.getRegistrationByAttendeeId(id);
		}



}
