package entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;


@Entity
@Table(name = "employees")
public class Employee {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@NotBlank(message = "Name is required")
private String name;


@Email(message = "Email should be valid")
@NotBlank(message = "Email is required")
@Column(unique = true)
private String email;


@PositiveOrZero(message = "Salary must be zero or positive")
private Double salary;


private String department;


// Constructors
public Employee() {}


public Employee(String name, String email, String department, Double salary) {

	this.name = name;
	this.email = email;
	this.department = department;
	this.salary = salary;
}


// Getters and Setters
public Long getId() {
	return id;
}


public void setId(Long id) {
	this.id = id;
}


public String getName() {
	return name;
}


public void setName(String name) {
	this.name = name;
}


public String getEmail() {
	return email;
}


public void setEmail(String email) {
	this.email = email;
}


public Object getDepartment() {
	return department;
}


public void setDepartment(Object department2) {
	this.department = department;
}


public Object getSalary() {
	return salary;
}


public void setSalary(Object salary2) {
	this.salary = salary;
	
}

}