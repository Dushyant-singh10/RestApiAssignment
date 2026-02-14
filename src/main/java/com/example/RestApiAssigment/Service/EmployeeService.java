package com.example.RestApiAssigment.Service;

import com.example.RestApiAssigment.Exceptions.EmployyeNotFound;
import com.example.RestApiAssigment.Model.Employee;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class EmployeeService {

    private static List<Employee> employees = new ArrayList<>();
    private static int employeesCount = 4;

    static {
        employees.add(new Employee(1, 12, "Dushyant singh"));
        employees.add(new Employee(2, 13, "manish"));
        employees.add(new Employee(3, 32, "rahul"));
        employees.add(new Employee(4, 21, "sagar"));
    }

    // GET all employees
    public List<Employee> findAll() {
        return employees;
    }


    // DELETE employee by id
    public void deleteById(int id) {
        Predicate<Employee> predicate =
                employee -> employee.getId() == id;

        employees.removeIf(predicate);
    }

    // SAVE new employee
    public Employee save(Employee employee) {
        employee.setId(++employeesCount);
        employees.add(employee);
        return employee;
    }

    // to find one employee
    public Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }

        }
        throw new EmployyeNotFound("employee not found" + id);


    }

    public Employee updateEmployee(int id, Employee updatedEmployee) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setName(updatedEmployee.getName());
                emp.setAge(updatedEmployee.getAge());
                return emp;
            }
        }
        throw new EmployyeNotFound("Employee with id " + id + " not found");
    }
}
