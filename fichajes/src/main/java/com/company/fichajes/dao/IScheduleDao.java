package com.company.fichajes.dao;
import org.springframework.data.repository.CrudRepository;
import com.company.fichajes.model.Schedule;


public interface IScheduleDao extends CrudRepository<Schedule, Long>{

}
