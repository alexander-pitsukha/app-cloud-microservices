package com.alexander.services.library.controller;

import com.alexander.services.library.dto.AbstractLongIdentifiableDto;
import com.alexander.services.library.dto.AutocompleteData;
import com.alexander.services.library.service.Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@Slf4j
public abstract class BaseController<S extends Service<D, Page<D>, List<AutocompleteData>, Long>, D extends AbstractLongIdentifiableDto> extends AbstractController<S, D> {

    private final S service;

    protected BaseController(S service) {
        super(service);
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<D> save(@RequestBody @Validated D d) {
        log.info("{} save: {}", service.getEntityClassName(), d);
        var dto = service.save(d);
        return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri()).body(dto);
    }

}
