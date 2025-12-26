package controller;

import entity.Employee;
import service.EmployeeService;
import jakarta.validation.Valid;
import java.util.List;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {


private final EmployeeService employeeService;


public EmployeeController(EmployeeService employeeService) {
this.employeeService = employeeService;
}


@PostMapping
public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
Employee created = employeeService.createEmployee(employee);
return new ResponseEntity<>(created, HttpStatus.CREATED);
}


@GetMapping
public ResponseEntity<@Nullable Object> getAllEmployees(@RequestParam(value = "name", required = false) String name,
@RequestParam(value = "department", required = false) String dep) {
if (name != null) {
	return ResponseEntity.ok(employeeService.searchByName(name));
}

if (dep != null) {
	return ResponseEntity.ok(employeeService.getByDepartment(dep));
}

return ResponseEntity.ok(employeeService.getAllEmployees());

}


//@GetMapping("/{id}")
}