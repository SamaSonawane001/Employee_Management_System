package com.example.serviceIMPL;

import com.example.model.Employee;
import com.example.repository.EmployeeRepo;
import com.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceIMPL implements EmployeeService {
  @Autowired
    public EmployeeRepo employeeRepo;

    @Override
    public Employee addEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    @Transactional
    public String removeEmployee(int id) {
        if (employeeRepo.existsById(id)) {
            employeeRepo.deleteById(id);

            employeeRepo.resetAutoIncrement();

            return "Employee deleted successfully. Deleted ID: " + id;
        } else {
            return "Employee not found, ID: " + id;
        }
    }


    @Override
    public Optional<Employee> findEmpById(int id) {
        Optional<Employee> emp= employeeRepo.findById(id);

        if(emp.isPresent()){
            return emp;
        }
        else {
            return null;
        }
    }

    @Override
    public List<Employee> getAllEmployee() {
        List<Employee> empList = employeeRepo.findAll();
        return empList;
    }


    @Override
    public String updateEmp(int id, Employee updatedEmp) {
        Optional<Employee> empOptional = employeeRepo.findById(id);

        if (empOptional.isPresent()) {
            Employee emp = empOptional.get();

            if (updatedEmp.getName() != null) {
                emp.setName(updatedEmp.getName());
            }
            if (updatedEmp.getAge() != 0) {
                emp.setAge(updatedEmp.getAge());
            }
            if (updatedEmp.getSalary() != 0) {
                emp.setSalary(updatedEmp.getSalary());
            }
            if (updatedEmp.getState() != null) {
                emp.setState(updatedEmp.getState());
            }
            if (updatedEmp.getJobType() != null) {
                emp.setJobType(updatedEmp.getJobType());
            }

            employeeRepo.save(emp);
            return "Employee updated successfully, id is : " + id;
        } else {
            return "Employee not found, id is : " + id;
        }
    }


}
