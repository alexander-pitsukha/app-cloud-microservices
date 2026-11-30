package com.alexander.services.organization.controller;

import com.alexander.services.library.controller.BaseController;
import com.alexander.services.library.dto.DepartmentDto;
import com.alexander.services.library.dto.EmployeeDto;
import com.alexander.services.library.dto.OrganizationDto;
import com.alexander.services.organization.client.DepartmentClient;
import com.alexander.services.organization.client.EmployeeClient;
import com.alexander.services.organization.service.OrganizationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class OrganizationController extends BaseController<OrganizationService, OrganizationDto> {

    private final OrganizationService organizationService;
    private final DepartmentClient departmentClient;
    private final EmployeeClient employeeClient;

    public OrganizationController(OrganizationService organizationService, DepartmentClient departmentClient, EmployeeClient employeeClient) {
        super(organizationService);
        this.organizationService = organizationService;
        this.departmentClient = departmentClient;
        this.employeeClient = employeeClient;
    }

    @GetMapping("{id}/with-departments")
    public ResponseEntity<OrganizationDto> getByIdWithDepartments(@PathVariable Long id) {
        log.info("{} get: id={} with departments", organizationService.getEntityClassName(), id);
        var organizationDto = organizationService.findById(id);
        ResponseEntity<List<DepartmentDto>> response = departmentClient.findByOrganization(id);
        if (response.getStatusCode().is2xxSuccessful()) {
            organizationDto.setDepartments(response.getBody());
        }
        return ResponseEntity.ok(organizationDto);
    }

    @GetMapping("{id}/with-departments-and-employees")
    public ResponseEntity<OrganizationDto> getByIdWithDepartmentsAndEmployees(@PathVariable Long id) {
        log.info("{} get: id={} with departments and employees", organizationService.getEntityClassName(), id);
        var organizationDto = organizationService.findById(id);
        ResponseEntity<List<DepartmentDto>> response = departmentClient.findByOrganizationWithEmployees(id);
        if (response.getStatusCode().is2xxSuccessful()) {
            organizationDto.setDepartments(response.getBody());
        }
        return ResponseEntity.ok(organizationDto);
    }

    @GetMapping("{id}/with-employees")
    public ResponseEntity<OrganizationDto> getByIdWithEmployees(@PathVariable Long id) {
        log.info("{} find : id={} with employees", organizationService.getEntityClassName(), id);
        var organizationDto = organizationService.findById(id);
        ResponseEntity<List<EmployeeDto>> response = employeeClient.findByOrganization(id);
        if (response.getStatusCode().is2xxSuccessful()) {
            organizationDto.setEmployees(response.getBody());
        }
        return ResponseEntity.ok(organizationDto);
    }

}
