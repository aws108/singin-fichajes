package com.company.response;
import java.util.List;
import com.company.fichajes.model.Schedule;

import lombok.Data;

@Data
public class ScheduleResponse {
	private List<Schedule> schedule;
}
