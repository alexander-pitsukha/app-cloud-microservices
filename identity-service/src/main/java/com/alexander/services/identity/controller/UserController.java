package com.alexander.services.identity.controller;

import com.alexander.services.identity.controller.request.UserRequest;
import com.alexander.services.identity.dto.AuditLoginDto;
import com.alexander.services.identity.dto.RoleDto;
import com.alexander.services.identity.dto.UserDto;
import com.alexander.services.identity.service.UserService;
import com.alexander.services.library.controller.AbstractController;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("users")
@Slf4j
public class UserController extends AbstractController<UserService, UserDto> {

    private final UserService userService;

    public UserController(UserService userService) {
        super(userService);
        this.userService = userService;
    }

    @GetMapping("{id}/role")
    @PreAuthorize("@userSecurity.hasUserId(authentication, #id) or hasAuthority('ADMIN')")
    public ResponseEntity<RoleDto> getUserRole(@PathVariable Long id) {
        log.info("{} role get: id={}", userService.getEntityClassName(), id);
        return ResponseEntity.ok(userService.findUserRole(id));
    }

    @GetMapping("audit-logins")
    public ResponseEntity<Page<AuditLoginDto>> getUserAuditLogins(@RequestParam(required = false) Integer page, @RequestParam(required = false) Integer size) {
        log.info("{} audit logins get", userService.getEntityClassName());
        return ResponseEntity.ok(userService.findUserAuditLogins(page != null ? page : 0, size != null ? size : 0));
    }

    @GetMapping("last-audit-login")
    public ResponseEntity<List<AuditLoginDto>> getUserLastAuditLogins() {
        log.info("{} last audit login get", userService.getEntityClassName());
        return ResponseEntity.ok(userService.findUserAuditLogins());
    }

    @GetMapping("{id}/audit-logins")
    public ResponseEntity<List<AuditLoginDto>> getUserAuditLogins(@PathVariable Long id) {
        log.info("{} audit logins get: id={}", userService.getEntityClassName(), id);
        return ResponseEntity.ok(userService.findUserAuditLogins(id));
    }

    @PostMapping
    public ResponseEntity<UserDto> save(@RequestBody @Validated UserRequest userRequest) {
        log.info("{} save: {}", userService.getEntityClassName(), userRequest);
        var dto = userService.save(userRequest);
        return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri()).body(dto);
    }

}
