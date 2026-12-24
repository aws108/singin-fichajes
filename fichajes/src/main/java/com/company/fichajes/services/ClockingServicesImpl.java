package com.company.fichajes.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<ClockingResponseRest> searchById(Long id) {
		ClockingResponseRest response = new ClockingResponseRest();
		List<Clocking> list = new ArrayList<>();

		try {
			Optional<Clocking> clocking = clockingDao.findById(id); // optional porque puede no encontrar nada, puede que haya un valor, o puede que no
			if(clocking.isPresent()) { // si existe el horario
				list.add(clocking.get());
				response.getClockingResponse().setClocking(list); // guarda la lista con los horarios
				response.setMetadata("Respuesta ok", "200", "Fichaje encontrado");
			} else {
				response.setMetadata("Respuesta fail", "400", "Fichaje no encontrado");
				return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.NOT_FOUND);
			}
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al consultar por id");
			return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.OK);
	}

	@Override
	@Transactional 
	public ResponseEntity<ClockingResponseRest> save(Clocking clock) {
		ClockingResponseRest response = new ClockingResponseRest();
		List<Clocking> list = new ArrayList<>();

		try {
			Clocking clockSaved = clockingDao.save(clock); 
			if(clockSaved !=null) { 
				list.add(clockSaved);
				response.getClockingResponse().setClocking(list);
				response.setMetadata("Respuesta ok", "200", "Fichaje guardado");
			}else {
				response.setMetadata("Respuesta fail", "404", "Fichaje no guardado");
				return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.BAD_REQUEST);
			}
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al guardar el fichaje");
			return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.OK);
	}
	
	@Override
	@Transactional
	public ResponseEntity<ClockingResponseRest> update(Clocking clock, Long id) {
		ClockingResponseRest response = new ClockingResponseRest();
		List<Clocking> list = new ArrayList<>();
		try {
			Optional<Clocking> clockSearchById = clockingDao.findById(id); 
			if(clockSearchById.isPresent()) {
				clockSearchById.get().setEmployee(clock.getEmployee());
				clockSearchById.get().setDate(clock.getDate());
				clockSearchById.get().setTime(clock.getTime());
				clockSearchById.get().setType(clock.getType());
				
				Clocking clockingToUpdate = clockingDao.save(clockSearchById.get());
				if(clockingToUpdate!=null) {
					list.add(clockingToUpdate); 
					response.getClockingResponse().setClocking(list); 
					response.setMetadata("Respuesta ok", "200", "Fichaje actualizado");
				}else {
					response.setMetadata("Respuesta fail", "400", "Fichaje no actualizado");
					return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.BAD_REQUEST);
				}
			} else {
				response.setMetadata("Respuesta fail", "404", "Fichaje no encontrado");
				return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
			response.setMetadata("Respuesta fail", "500", "Error al actualizar el fichaje");
			return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.OK);
	}
	
	@Override
	@Transactional
	public ResponseEntity<ClockingResponseRest> deleteById(Long id) {
		ClockingResponseRest response = new ClockingResponseRest(); 
		try {
			Optional<Clocking> clocking = clockingDao.findById(id);
			if(clocking.isPresent()) {
				clockingDao.deleteById(id);
	            response.setMetadata("Respuesta ok", "200", "Empleado eliminado");
	        } else {
	            response.setMetadata("Respuesta fail", "404", "Empleado no encontrado");
	            return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.NOT_FOUND);
	        }
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al eliminar");
			return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ClockingResponseRest>(response, HttpStatus.OK);
	}

}
