package com.cognizant.springrest.dao;

import com.cognizant.springrest.service.exception.EmployeeNotFoundException;
import com.cognizant.springrest.model.Employee;
import jakarta.annotation.PostConstruct;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Repository
public class EmployeeDao {

    private static List<Employee> EMPLOYEE_LIST;

    @PostConstruct
    public void initialize() {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("employee.xml");

        EMPLOYEE_LIST =
                context.getBean("employeeList", ArrayList.class);
    }

    public List<Employee> getAllEmployees() {
        return EMPLOYEE_LIST;
    }

    public Employee getEmployee(int id) throws EmployeeNotFoundException {

        for (Employee employee : EMPLOYEE_LIST) {

            if (employee.getId().equals(id)) {
                return employee;
            }
        }

        throw new EmployeeNotFoundException();
    }

    public void updateEmployee(Employee updatedEmployee)
            throws EmployeeNotFoundException {

        for (int i = 0; i < EMPLOYEE_LIST.size(); i++) {

            Employee employee = EMPLOYEE_LIST.get(i);

            if (employee.getId().equals(updatedEmployee.getId())) {

                EMPLOYEE_LIST.set(i, updatedEmployee);
                return;
            }
        }

        throw new EmployeeNotFoundException();
    }

    public void deleteEmployee(int id) throws EmployeeNotFoundException {

        Iterator<Employee> iterator = EMPLOYEE_LIST.iterator();

        while (iterator.hasNext()) {

            Employee employee = iterator.next();

            if (employee.getId().equals(id)) {

                iterator.remove();
                return;
            }
        }

        throw new EmployeeNotFoundException();
    }
}