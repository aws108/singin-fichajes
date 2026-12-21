package com.company.fichajes.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.fichajes.dao.IClockingDao;
import com.company.fichajes.model.Clocking;
import com.company.response.ClockingResponseRest;


@Service
public class ClockingServicesImpl implements IClockingService{
	@Autowired
	private IClockingDao clockingDao;

	@Override
	@Transactional(readOnly =true)
	public ResponseEntity<ClockingResponseRest> search() {
		ClockingResponseRest response = new ClockingResponseRest();
		try {
			List<Clocking> clocking = (List<Clocking>) clockingDao.findAll(); 
			response.getClockingResponse().setClocking(clocking);
			response.setMetadata("Respuesta ok", "200", "Respuesta exitosa");
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Respuesta fallida");
			return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.OK);
	}

}
