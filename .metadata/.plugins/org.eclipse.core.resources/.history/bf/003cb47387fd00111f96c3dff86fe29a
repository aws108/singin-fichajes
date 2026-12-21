package com.company.fichajes.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.fichajes.dao.IScheduleDao;
import com.company.fichajes.model.Schedule;
import com.company.response.ScheduleResponseRest;

@Service
public class ScheduleServicesImpl implements IScheduleService{
	@Autowired
	private IScheduleDao scheduleDao;

	@Override
	@Transactional(readOnly =true)
	public ResponseEntity<ScheduleResponseRest> search() { 
		ScheduleResponseRest response = new ScheduleResponseRest();
		try {
			List<Schedule> schedule = (List<Schedule>) scheduleDao.findAll();
			response.getScheduleResponse().setSchedule(schedule);
			response.setMetadata("Respuesta ok", "200", "Respuesta exitosa");
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Respuesta fallida");
			return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.OK);
	}

}
