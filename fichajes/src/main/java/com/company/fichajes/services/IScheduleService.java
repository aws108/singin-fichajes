package com.company.fichajes.services;
import org.springframework.http.ResponseEntity;
import com.company.fichajes.model.Schedule;
import com.company.response.ScheduleResponseRest;

public interface IScheduleService { 
	public ResponseEntity<ScheduleResponseRest> search();
	public ResponseEntity<ScheduleResponseRest> searchById(Long id);
	public ResponseEntity<ScheduleResponseRest> save(Schedule schedule);
	public ResponseEntity<ScheduleResponseRest> update(Schedule schedule, Long id);
	public ResponseEntity<ScheduleResponseRest> deleteById(Long id);
}
