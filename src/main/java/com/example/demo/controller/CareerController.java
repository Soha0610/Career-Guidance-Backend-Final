package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Career;
import com.example.demo.service.CareerService;

import java.util.List;

@RestController
@RequestMapping("/careers")
@CrossOrigin("*")
public class CareerController {

    @Autowired
    private CareerService service;

    @GetMapping
    public List<Career> getCareers() {
        return service.getAllCareers();
    }

    @PostMapping
    public Career addCareer(@RequestBody Career career) {
        return service.saveCareer(career);
    }

    // NEW: Admin can delete a career by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCareer(@PathVariable Long id) {
        service.deleteCareer(id);
        return ResponseEntity.ok("Deleted");
    }
}
