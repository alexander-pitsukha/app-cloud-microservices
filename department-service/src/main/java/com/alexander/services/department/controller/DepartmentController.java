package com.alexander.services.department.controller;

import com.alexander.services.department.client.EmployeeClient;
import com.alexander.services.department.service.DepartmentService;
import com.alexander.services.library.controller.BaseController;
import com.alexander.services.library.dto.DepartmentDto;
import com.alexander.services.library.dto.EmployeeDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class DepartmentController extends BaseController<DepartmentService, DepartmentDto> {

    private final DepartmentService departmentService;
    private final EmployeeClient employeeClient;

    public DepartmentController(DepartmentService departmentService, EmployeeClient employeeClient) {
        super(departmentService);
        this.departmentService = departmentService;
        this.employeeClient = employeeClient;
    }

    @GetMapping("{id}/with-employees")
    public ResponseEntity<DepartmentDto> getByIdWithEmployees(@PathVariable Long id) {
        log.info("{} get: id={} with employees", departmentService.getEntityClassName(), id);
        var departmentDto = departmentService.findById(id);
        ResponseEntity<List<EmployeeDto>> response = employeeClient.getByDepartment(departmentDto.getId());
        if (response.getStatusCode().is2xxSuccessful()) {
            departmentDto.setEmployees(response.getBody());
        }
        return ResponseEntity.ok(departmentDto);
    }

    @GetMapping("organization/{organizationId}")
    public ResponseEntity<List<DepartmentDto>> getByOrganization(@PathVariable Long organizationId) {
        log.info("{} get: organizationId={}", departmentService.getEntityClassName(), organizationId);
        return ResponseEntity.ok(departmentService.findByOrganization(organizationId));
    }

    @GetMapping("organization/{organizationId}/with-employees")
    public ResponseEntity<List<DepartmentDto>> getByOrganizationWithEmployees(@PathVariable Long organizationId) {
        log.info("{} get: organizationId={} with employees", departmentService.getEntityClassName(), organizationId);
        List<DepartmentDto> departmentDtos = departmentService.findByOrganizationWithEmployees(organizationId);
        departmentDtos.forEach(dto -> {
            ResponseEntity<List<EmployeeDto>> response = employeeClient.getByDepartment(dto.getId());
            if (response.getStatusCode().is2xxSuccessful()) {
                dto.setEmployees(response.getBody());
            }
        });
        return ResponseEntity.ok(departmentDtos);
    }

}
