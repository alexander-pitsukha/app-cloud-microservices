package com.alexander.services.identity.controller;

import com.alexander.services.identity.dto.RoleDto;
import com.alexander.services.identity.service.RoleService;
import com.alexander.services.library.controller.BaseController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("roles")
public class RoleController extends BaseController<RoleService, RoleDto> {

    public RoleController(RoleService roleService) {
        super(roleService);
    }

}
