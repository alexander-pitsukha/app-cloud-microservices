package com.alexander.services.employee.controller;

import com.alexander.services.employee.service.EmployeeService;
import com.alexander.services.library.controller.BaseController;
import com.alexander.services.library.dto.EmployeeDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class EmployeeController extends BaseController<EmployeeService, EmployeeDto> {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        super(employeeService);
        this.employeeService = employeeService;
    }

    @GetMapping("department/{departmentId}")
    public ResponseEntity<List<EmployeeDto>> getByDepartment(@PathVariable Long departmentId) {
        log.info("Employee get: departmentId={}", departmentId);
        return ResponseEntity.ok(employeeService.findByDepartment(departmentId));
    }

    @GetMapping("organization/{organizationId}")
    public ResponseEntity<List<EmployeeDto>> getByOrganization(@PathVariable Long organizationId) {
        log.info("Employee get: organizationId={}", organizationId);
        return ResponseEntity.ok(employeeService.findByOrganization(organizationId));
    }

}
