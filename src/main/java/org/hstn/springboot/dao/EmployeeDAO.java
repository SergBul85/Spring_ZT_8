package org.hstn.springboot.dao;



import org.hstn.springboot.entity.Employee;

import java.util.List;

public interface EmployeeDAO {
    public List<Employee> getAllEmployees();

//    public void saveEmployees(Employee employee);
//
//    public Employee getEmployee(int id);
//
//    void deleteEmployee(int id);
}
