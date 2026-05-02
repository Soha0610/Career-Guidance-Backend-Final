package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Session;
import com.example.demo.repository.SessionRepository;

import java.util.List;

@Service
public class SessionService {

    @Autowired
    private SessionRepository repo;

    public List<Session> getAllSessions() {
        return repo.findAll();
    }

    public Session saveSession(Session session) {
        return repo.save(session);
    }
}