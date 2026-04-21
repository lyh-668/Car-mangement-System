package com.example.carmanagement.controller;

import com.example.carmanagement.dto.CarRequest;
import com.example.carmanagement.model.Car;
import com.example.carmanagement.service.CarService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@CrossOrigin(origins = "http://localhost:5173")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<Car> list(@RequestParam(required = false) String keyword, 
                          @RequestParam(required = false) String status) {
        if ((keyword != null && !keyword.trim().isEmpty()) || (status != null && !status.trim().isEmpty())) {
            return carService.search(keyword, status);
        }
        return carService.findAll();
    }

    @GetMapping("/{id}")
    public Car get(@PathVariable Long id) {
        return carService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "车辆不存在"));
    }

    @PostMapping
    public ResponseEntity<Car> create(@Valid @RequestBody CarRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carService.create(request));
    }

    @PutMapping("/{id}")
    public Car update(@PathVariable Long id, @Valid @RequestBody CarRequest request) {
        return carService.update(id, request)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "车辆不存在"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!carService.delete(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "车辆不存在");
        }
        return ResponseEntity.noContent().build();
    }
}
