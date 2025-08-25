package com.sofka.technical.test.controller;

import com.sofka.technical.test.model.dto.ReportDTO;
import com.sofka.technical.test.service.MovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.List;

@RestController
@RequestMapping(path = "/api/reportes")
@RequiredArgsConstructor
public class ReportsController {


    private final MovementService movementService;


    @GetMapping(path = "/")
    public ResponseEntity<List<ReportDTO>> getAll(@RequestParam String fechaDesde, @RequestParam String fechaHasta) {
        return new ResponseEntity<>(movementService.getMovements(fechaDesde, fechaHasta), HttpStatus.OK);

    }


}
