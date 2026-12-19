package com.company.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeesResponseRest extends ResponseRest{
	private EmployeesResponse employeesResponse = new EmployeesResponse();
}

//┌──────────────────────────┐
//│      ResponseRest        │
//│ (metadata generico)      │
//├──────────────────────────┤
//│ metadata: List<Map>      │
//│   - type                 │
//│   - code                 │
//│   - date                 │
//└──────────┬───────────────┘
//           │ extends
//           │
//┌──────────▼───────────────┐       ┌──────────────────────────┐
//│  EmployeesResponseRest   │       │   EmployeesResponse      │
//├──────────────────────────┤       ├──────────────────────────┤
//│ employeesResponse ───────┼──────>│ employees: List<Employee>│
//└──────────────────────────┘       └──────────────────────────┘
//
//Lo que llega al frontend:
//{
//"metadata": [{ "type":"response", "code":"200", "date":"OK" }],
//"employeesResponse": {
//  "employees": [{ id:1, name:"Antonio", ... }]
//}
//}