package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Career;
import com.example.demo.repository.CareerRepository;

import java.util.List;

@Service
public class CareerService {

    @Autowired
    private CareerRepository repo;

    public List<Career> getAllCareers() {
        return repo.findAll();
    }

    public Career saveCareer(Career career) {
        return repo.save(career);
    }

    // NEW: Delete by ID
    public void deleteCareer(Long id) {
        repo.deleteById(id);
    }
}
