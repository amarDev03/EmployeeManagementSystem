package com.amar.ems.service.impl;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.amar.ems.dto.EmployeeDto;
import com.amar.ems.entity.Employee;
import com.amar.ems.exception.ResourceNotFoundException;
import com.amar.ems.repository.EmployeeRepository;
import com.amar.ems.service.EmailService;
import com.amar.ems.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	private final ModelMapper modelMapper;
	private final EmployeeRepository employeeRepository;
	private final EmailService emailService;
	
	public EmployeeServiceImpl(ModelMapper modelMapper, EmployeeRepository employeeRepository,EmailService emailService) {
	
		this.modelMapper = modelMapper;
		this.employeeRepository = employeeRepository;
		this.emailService = emailService;
	}

	@Override
	public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
		
		Employee employee = modelMapper.map(employeeDto, Employee.class);
		
		Employee savedEmployee = employeeRepository.save(employee);
		
		EmployeeDto dto = modelMapper.map(savedEmployee, EmployeeDto.class);
		
		dto.setPhotoUrl(ServletUriComponentsBuilder.fromCurrentContextPath()
				
				.path("/api/employees/photo/")
				.path(savedEmployee.getPhoto())
				.toUriString());
		
		emailService.sendEmail(
				dto.getEmail(),
				"Welcome to Employee Management System",
				"Hello "+ dto.getFirstName() + 
				",\n\nWelcome to Employee Management System.\n\nYour account has been created successfully.");
		
	       return dto;
		
	//	return modelMapper.map(savedEmployee, EmployeeDto.class);
	}
	
	@Override
	public Page<EmployeeDto> getAllEmployees(int pageNo, int pageSize, String sortBy, String sortDir){
		
		Sort sort = sortDir.equalsIgnoreCase("asc")?
		Sort.by(sortBy).ascending():
		Sort.by(sortBy).descending();
		
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
		
		Page<Employee> employees = employeeRepository.findAll(pageable);
		
		return employees.map(employee -> modelMapper.map(employee, EmployeeDto.class));
	}
	
	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {

	    Employee employee = employeeRepository.findById(employeeId).orElseThrow(() ->
	    new ResourceNotFoundException("Employee not found with id : " + employeeId));

	    return modelMapper.map(employee, EmployeeDto.class);
	}
	
	@Override
	public EmployeeDto updateEmployee(EmployeeDto employeeDto) {

	    Employee employee = modelMapper.map(employeeDto, Employee.class);

	    Employee updatedEmployee = employeeRepository.save(employee);
	    
	    EmployeeDto dto = modelMapper.map(updatedEmployee, EmployeeDto.class);
	    
	    dto.setPhotoUrl(ServletUriComponentsBuilder.fromCurrentContextPath()
	    		.path("/api/employees/photo/")
	    		.path(updatedEmployee.getPhoto())
	    		.toUriString());
	    
	    		 return dto;

	//    return modelMapper.map(updatedEmployee, EmployeeDto.class);
	}
	
	@Override
	public void deleteEmployee(Long id) {	
		
		employeeRepository.deleteById(id);
	}
	
	@Override
	public List<EmployeeDto> searchEmployees(String firstName){
		
		List<Employee> employees = employeeRepository.findByFirstNameContainingIgnoreCase(firstName);
		
		return employees.stream().map(employee -> modelMapper.map(employee, EmployeeDto.class)).toList();
	}	
	
	@Override
	public EmployeeDto getEmployeeByEmail(String email) {
		
		Employee employee = employeeRepository.findByEmail(email);
		
		return modelMapper.map(employee, EmployeeDto.class);
	}
	
	@Override
	public EmployeeDto getEmployeeByEmailNative(String email) {
		
		Employee employee = employeeRepository.FindByEmailNative(email);
		
		return modelMapper.map(employee, EmployeeDto.class);
	}
}