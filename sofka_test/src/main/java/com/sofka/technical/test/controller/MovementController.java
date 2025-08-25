package com.sofka.technical.test.controller;

import com.sofka.technical.test.model.Movement;
import com.sofka.technical.test.model.dto.MovementDTO;
import com.sofka.technical.test.service.MovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/movimientos")
@RequiredArgsConstructor
public class MovementController {

    private final MovementService movementService;

    @GetMapping(path = "/")
    public List<Movement> getAll() {
        return movementService.findAll();
    }

    @GetMapping("/{id}")
    public Movement findById(@PathVariable String id) {
        return movementService.findById(id);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Movement create(@RequestBody MovementDTO movementDTO) {
        return movementService.create(movementDTO);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Movement update(@RequestBody Movement movement, @PathVariable String id) {
        return movementService.update(id, movement);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        movementService.delete(id);
    }
}