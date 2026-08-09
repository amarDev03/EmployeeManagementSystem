package com.amar.ems.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.amar.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	
	List<Employee> findByFirstNameContainingIgnoreCase(String firstName);
	
	Employee findByEmail (String email);
	
	@Query(value = "SELECT * FROM employee WHERE email = :email", nativeQuery = true)
	Employee FindByEmailNative (String email);
}