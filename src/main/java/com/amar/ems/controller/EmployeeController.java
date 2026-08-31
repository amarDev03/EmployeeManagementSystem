package com.amar.ems.controller;

import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.amar.ems.dto.EmployeeDto;
import com.amar.ems.service.EmployeeService;
import com.amar.ems.service.FileStorageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;
    private FileStorageService fileStorageService;

    public EmployeeController(EmployeeService employeeService,FileStorageService fileStorageService) {
    	
        this.employeeService = employeeService;
        this.fileStorageService = fileStorageService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmployeeDto> saveEmployee(

        @Valid @RequestPart("employee") EmployeeDto employeeDto,@RequestPart("photo") MultipartFile photo) {
    	
        String fileName = fileStorageService.saveFile(photo);

        employeeDto.setPhoto(fileName);

        EmployeeDto savedEmployee = employeeService.saveEmployee(employeeDto);

        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/pagination")
    public ResponseEntity <Page<EmployeeDto>> getAllEmployeesPagination(
    		
    		@RequestParam(defaultValue = "0") int pageNo,
    		@RequestParam(defaultValue = "5") int pageSize, 
    		@RequestParam(defaultValue = "id")  String sortBy,
    		@RequestParam(defaultValue = "asc") String sortDir) {
    	
    		Page<EmployeeDto> employees = employeeService.getAllEmployees(pageNo, pageSize, sortBy, sortDir);
    	
    		return ResponseEntity.ok(employees);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/search")
    public ResponseEntity<List<EmployeeDto>> searchEmployees(@RequestParam ("firstName") String firstName){
    	
    		List<EmployeeDto> employees = employeeService.searchEmployees(firstName);
    		
    		return ResponseEntity.ok(employees);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/email")
    public ResponseEntity<EmployeeDto>getEmployeeByEmail(@RequestParam ("email")String email){
    	
    		EmployeeDto employeeDto = employeeService.getEmployeeByEmail(email);
    		
    		return ResponseEntity.ok(employeeDto); 
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/email/native")
    public ResponseEntity<EmployeeDto>getEmployeeByEmailNative(@RequestParam ("email")String email){
    	
    		EmployeeDto employeeDto = employeeService.getEmployeeByEmailNative(email);
    	
    		return ResponseEntity.ok(employeeDto);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId) {
    	
    		EmployeeDto employee = employeeService.getEmployeeById(employeeId);
    	
    		return ResponseEntity.ok(employee);
    }
    
    @GetMapping("/photo/{fileName}")
    public ResponseEntity<Resource> getPhoto(@PathVariable String fileName) {

        Resource resource = fileStorageService.loadFile(fileName);

        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(resource);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(value = "{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long id, @Valid 
    		@RequestPart("employee") EmployeeDto employeeDto,
            @RequestPart(value = "photo", required = false) MultipartFile photo)  {
    	
    		employeeDto.setId(id);

    		if (photo != null && !photo.isEmpty()) {

    			String fileName = fileStorageService.saveFile(photo);
    			employeeDto.setPhoto(fileName);
    		}

    		EmployeeDto updateEmployee = employeeService.updateEmployee(employeeDto);

    		return ResponseEntity.ok(updateEmployee);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id) {
    	
        	employeeService.deleteEmployee(id);
        	
        	return ResponseEntity.ok("Employee deleted successfully!");   		
    } 
}