package org.lessons.java.project_final_auto_java.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.lessons.java.project_final_auto_java.dto.AutoResponseDTO;
import org.lessons.java.project_final_auto_java.model.Automobile;
import org.lessons.java.project_final_auto_java.service.AutomobileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping("/automobili/api")
public class AutomobileRestController {

    @Autowired
    private AutomobileService automobileService;

    @GetMapping
    public ResponseEntity<List<AutoResponseDTO>> index() {
        List<AutoResponseDTO> dtoList = automobileService.findAll()
                .stream()
                .map(AutomobileService::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutoResponseDTO> show(@PathVariable Integer id) {
        Optional<Automobile> automobileOpt = automobileService.getById(id);
        if (automobileOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        AutoResponseDTO dto = AutomobileService.toDto(automobileOpt.get());
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<AutoResponseDTO> store(@Valid @RequestBody Automobile automobile) {
        Automobile saved = automobileService.create(automobile);
        AutoResponseDTO dto = AutomobileService.toDto(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutoResponseDTO> update(@Valid @RequestBody Automobile automobile, @PathVariable Integer id) {
        Optional<Automobile> automobileOpt = automobileService.getById(id);
        if (automobileOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        automobile.setId(id);
        Automobile updated = automobileService.update(automobile);
        AutoResponseDTO dto = AutomobileService.toDto(updated);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<Automobile> automobileOpt = automobileService.getById(id);
        if (automobileOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        automobileService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
