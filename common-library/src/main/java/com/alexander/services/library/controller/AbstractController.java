package com.alexander.services.library.controller;

import com.alexander.services.library.dto.AbstractLongIdentifiableDto;
import com.alexander.services.library.dto.AutocompleteData;
import com.alexander.services.library.service.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public abstract class AbstractController<S extends Service<D, Page<D>, List<AutocompleteData>, Long>, D extends AbstractLongIdentifiableDto> {

    private final S service;

    @GetMapping
    public ResponseEntity<Page<D>> getAll(@RequestParam(required = false) Integer page, @RequestParam(required = false) Integer size) {
        log.info("{} get", service.getEntityClassName());
        return ResponseEntity.ok(service.findAll(page != null ? page : 0, size != null ? size : 0));
    }

    @GetMapping("autocomplete")
    public ResponseEntity<List<AutocompleteData>> getAutocomplete(@RequestParam String query, @RequestParam Integer limit) {
        log.info("{} get (autocomplete).", service.getEntityClassName());
        return ResponseEntity.ok(service.findAutocomplete(query, limit));
    }

    @GetMapping("{id}")
    public ResponseEntity<D> getById(@PathVariable Long id) {
        log.info("{} get: id={}", service.getEntityClassName(), id);
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("{id}")
    public ResponseEntity<D> update(@PathVariable Long id, @RequestBody @Validated D dto) {
        log.info("{} update id={}: {}", service.getEntityClassName(), id, dto);
        return ResponseEntity.accepted().body(service.update(id, dto));
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<HttpStatus> delete(@PathVariable Long id) {
        log.info("{} delete: id={}", service.getEntityClassName(), id);
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
