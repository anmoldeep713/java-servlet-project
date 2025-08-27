package com.anmol.basic.dao;
import java.sql.SQLException;
import java.util.*;

import com.anmol.basic.model.Employee;
import com.anmol.basic.model.Response;


public interface EmployeeDao {
	Response<Employee> addRecord(Employee employee) ;  
	
	Response<Integer> deleteRecord(Integer empId) ;
	
	Response<List<Employee>> showAllRecords()  ;
	
	Response<Employee> searchRecord(Integer empId) ;
	
	Response<List<Employee>> searchAllRecord(String empName) ;
	
	
	 Response<Employee> updateRecord(Employee employee);
}
