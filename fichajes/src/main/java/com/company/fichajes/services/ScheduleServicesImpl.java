package com.company.fichajes.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
	
	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<ScheduleResponseRest> searchById(Long id) {
		ScheduleResponseRest response = new ScheduleResponseRest();
		List<Schedule> list = new ArrayList<>();

		try {
			Optional<Schedule> schedule = scheduleDao.findById(id); 
			if(schedule.isPresent()) {
				list.add(schedule.get());
				response.getScheduleResponse().setSchedule(list);
				response.setMetadata("Respuesta ok", "200", "Horario encontrado");
			} else {
				response.setMetadata("Respuesta fail", "404", "Horario no encontrado");
				return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.NOT_FOUND);
			}
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al consultar por id");
			return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.OK);
	}
	
	@Override
	@Transactional 
	public ResponseEntity<ScheduleResponseRest> save(Schedule schedule) {
		ScheduleResponseRest response = new ScheduleResponseRest();
		List<Schedule> list = new ArrayList<>();

		try {
			Schedule scheduleSaved = scheduleDao.save(schedule); 
			if(scheduleSaved !=null) { 
				list.add(scheduleSaved);
				response.getScheduleResponse().setSchedule(list);
				response.setMetadata("Respuesta ok", "200", "Horario guardado");
			}else {
				response.setMetadata("Respuesta fail", "400", "Horario no guardado");
				return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.BAD_REQUEST);
			}
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al guardar el horario");
			return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.OK);
	}
	
	@Override
	@Transactional
	public ResponseEntity<ScheduleResponseRest> update(Schedule schedule, Long id) {
		ScheduleResponseRest response = new ScheduleResponseRest();
		List<Schedule> list = new ArrayList<>();
		try {
			Optional<Schedule> scheduleSearchById = scheduleDao.findById(id); 
			if(scheduleSearchById.isPresent()) {
				scheduleSearchById.get().setEmployee(schedule.getEmployee());
				scheduleSearchById.get().setStartTime(schedule.getStartTime());
				scheduleSearchById.get().setEndTime(schedule.getEndTime());
				scheduleSearchById.get().setLunchDuration(schedule.getLunchDuration());
				scheduleSearchById.get().setWeekDays(schedule.getWeekDays());
				
				Schedule scheduleToUpdate = scheduleDao.save(scheduleSearchById.get());
				if(scheduleToUpdate!=null) {
					list.add(scheduleToUpdate); 
					response.getScheduleResponse().setSchedule(list); 
					response.setMetadata("Respuesta ok", "200", "Horario actualizado");
				}else {
					response.setMetadata("Respuesta fail", "400", "Horario no actualizado");
					return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.BAD_REQUEST);
				}
			} else {
				response.setMetadata("Respuesta fail", "404", "Horario no encontrado");
				return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
			response.setMetadata("Respuesta fail", "500", "Error al actualizar el horario");
			return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.OK);
	}
	
	@Override
	@Transactional
	public ResponseEntity<ScheduleResponseRest> deleteById(Long id) {
		ScheduleResponseRest response = new ScheduleResponseRest(); 
		try {
			Optional<Schedule> schedule = scheduleDao.findById(id);
			if(schedule.isPresent()) {
				scheduleDao.deleteById(id);
	            response.setMetadata("Respuesta ok", "200", "Empleado eliminado");
	        } else {
	            response.setMetadata("Respuesta fail", "404", "Empleado no encontrado");
	            return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.NOT_FOUND);
	        }
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al eliminar");
			return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ScheduleResponseRest>(response, HttpStatus.OK);
	}

}
