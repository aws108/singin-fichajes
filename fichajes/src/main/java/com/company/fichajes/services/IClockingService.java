package com.company.fichajes.services;
import org.springframework.http.ResponseEntity;

import com.company.response.ClockingResponseRest;

public interface IClockingService { 
	
	public ResponseEntity<ClockingResponseRest> search();
	public ResponseEntity<ClockingResponseRest> searchById(Long id);
}
