package org.hstn.springboot.controller;

import org.hstn.springboot.entity.Employee;
import org.hstn.springboot.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MyController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employees")
    public List<Employee> showAllEmployees() {
        List<Employee> allEmployees = employeeService.getAllEmployees();
        return allEmployees;
    }

//    @GetMapping("/employees/{employeeId}")
//    public Employee getEmployee(@PathVariable("employeeId") int id) {
//        Employee employee = employeeService.getEmployee(id);
//        return employee;
//    }
//
//    @PostMapping("/employees")
//    public Employee addNewEmployee(@RequestBody Employee employee) {
//        employeeService.saveEmployees(employee);
//        return employee;
//    }
//
//    @PutMapping("/employees")
//    public Employee upodateEmployee(@RequestBody Employee employee) {
//        employeeService.saveEmployees(employee);
//        return employee;
//    }
//
//    @DeleteMapping("/employees/{employeeId}")
//    public String upodateEmployee(@PathVariable int employeeId) {
//        employeeService.deleteEmployee(employeeId);
//        return "Deleted employee with id " + employeeId;
//    }

}
