package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Session;
import com.example.demo.service.SessionService;

import java.util.List;

@RestController
@RequestMapping("/sessions")
@CrossOrigin("*")
public class SessionController {

    @Autowired
    private SessionService service;

    @GetMapping
    public List<Session> getSessions() {
        return service.getAllSessions();
    }

    @PostMapping
    public Session addSession(@RequestBody Session session) {
        return service.saveSession(session);
    }
}