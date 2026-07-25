package com.cognizant.springrest.service;

import com.cognizant.springrest.dao.EmployeeDao;
import com.cognizant.springrest.service.exception.EmployeeNotFoundException;
import com.cognizant.springrest.model.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeDao employeeDao;

    public List<Employee> getAllEmployees() {

        LOGGER.info("START");

        List<Employee> employeeList = employeeDao.getAllEmployees();

        LOGGER.debug("Employees : {}", employeeList);

        LOGGER.info("END");

        return employeeList;
    }

    public Employee getEmployee(int id)
            throws EmployeeNotFoundException {

        LOGGER.info("START");

        Employee employee = employeeDao.getEmployee(id);

        LOGGER.debug("Employee : {}", employee);

        LOGGER.info("END");

        return employee;
    }

    public void updateEmployee(Employee employee)
            throws EmployeeNotFoundException {

        LOGGER.info("START");

        employeeDao.updateEmployee(employee);

        LOGGER.info("END");
    }

    public void deleteEmployee(int id) throws EmployeeNotFoundException {

        LOGGER.info("START");

        employeeDao.deleteEmployee(id);

        LOGGER.info("END");
    }
}