package com.company.fichajes.services;
import org.springframework.http.ResponseEntity;

import com.company.fichajes.model.Clocking;
import com.company.response.ClockingResponseRest;

public interface IClockingService { 
	
	public ResponseEntity<ClockingResponseRest> search();
	public ResponseEntity<ClockingResponseRest> searchById(Long id);
	public ResponseEntity<ClockingResponseRest> save(Clocking clock);
	public ResponseEntity<ClockingResponseRest> update(Clocking clock, Long id);
	public ResponseEntity<ClockingResponseRest> deleteById(Long id);
}
