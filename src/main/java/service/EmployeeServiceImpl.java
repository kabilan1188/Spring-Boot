package service;

import entity.Employee;
import repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

 
@Service
public class EmployeeServiceImpl implements EmployeeService {


private final EmployeeRepository employeeRepository;


public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
	this.employeeRepository = employeeRepository;
}

public Employee createEmployee(Employee employee) {
	return employeeRepository.save(employee);
}


public List<Employee> getAllEmployees() {
	return employeeRepository.findAll();
}


public Employee getEmployeeById(Long id) {
	return employeeRepository.findById(id).orElseThrow();
}


public Employee updateEmployee(Long id, Employee employeeDetails) {
	Employee employee = getEmployeeById(id);
	employee.setName(employeeDetails.getName());
	employee.setEmail(employeeDetails.getEmail());
	employee.setDepartment(employeeDetails.getDepartment());
	employee.setSalary(employeeDetails.getSalary());
	return employeeRepository.save(employee);
}


public void deleteEmployee(Long id) {

	Employee employee = getEmployeeById(id);
	employeeRepository.delete(employee);
}


public List<Employee> searchByName(String name) {
	return employeeRepository.findByNameContainingIgnoreCase(name);
}


public List<Employee> getByDepartment(String department) {
	return employeeRepository.findByDepartmentIgnoreCase(department);
}
}
