package com.amar.ems.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.amar.ems.dto.EmployeeDto;

public interface EmployeeService {
	
	EmployeeDto saveEmployee(EmployeeDto employeeDto);
	
	Page<EmployeeDto> getAllEmployees(int pageNo, int pageSize, String sortBy, String sortDir);
	
	EmployeeDto getEmployeeById(Long id);
	
	EmployeeDto updateEmployee(EmployeeDto employeeDto);
	
	void deleteEmployee(Long id);
	
	List <EmployeeDto> searchEmployees(String firstName);
	
	EmployeeDto getEmployeeByEmail(String email);
	
	EmployeeDto getEmployeeByEmailNative(String email);

}