package com.cognizant.springrest.controller;

import com.cognizant.springrest.service.exception.EmployeeNotFoundException;
import com.cognizant.springrest.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Test
    void testUpdateEmployeeNotFound() throws Exception {

        String employeeJson = """
                {
                    "id":100,
                    "name":"John",
                    "salary":50000,
                    "permanent":true,
                    "dateOfBirth":"10/05/1998",
                    "department":{
                        "id":1,
                        "name":"IT"
                    },
                    "skills":[
                        {
                            "id":1,
                            "name":"Java"
                        }
                    ]
                }
                """;

        doThrow(new EmployeeNotFoundException())
                .when(employeeService)
                .updateEmployee(org.mockito.ArgumentMatchers.any());

        mockMvc.perform(put("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employeeJson))
                .andExpect(status().isNotFound());
    }
}