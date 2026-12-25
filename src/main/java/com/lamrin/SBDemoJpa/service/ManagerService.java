package com.lamrin.SBDemoJpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lamrin.SBDemoJpa.entity.Manager;
import com.lamrin.SBDemoJpa.repository.ManagerRepository;

@Service
public class ManagerService {

    @Autowired
    ManagerRepository repository;

    // Add Manager
    public void addManager(Manager obj) {
        repository.save(obj);
    }

    // Get Manager by ID
    public Manager getManager(int id) {

        Optional<Manager> obj = repository.findById(id);

        if (obj.isPresent())
            return obj.get();
        else
            return new Manager();
    }

    // Get All Managers
    public List<Manager> getAllManagers() {
        return repository.findAll();
    }

    // Delete Manager
    public void deleteManager(int id) {
        repository.deleteById(id);
    }
}
