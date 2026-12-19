package com.company.response;

import java.util.List;

import com.company.fichajes.model.Clocking;

import lombok.Data;

@Data
public class ClockingResponse {
	private List<Clocking> clocking;
}
