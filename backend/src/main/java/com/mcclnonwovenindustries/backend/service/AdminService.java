package com.mcclnonwovenindustries.backend.service;

import com.mcclnonwovenindustries.backend.entity.Admin;
import com.mcclnonwovenindustries.backend.repository.AdminRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository repository;

    public AdminService(AdminRepository repository) {
        this.repository = repository;
    }

    // Create Admin
    public Admin saveAdmin(Admin admin) {
        return repository.save(admin);
    }

    // Get All Admins
    public List<Admin> getAllAdmins() {
        return repository.findAll();
    }

    // Get Admin By ID
    public Optional<Admin> getAdminById(Long id) {
        return repository.findById(id);
    }

    // Get Admin By Email
    public Optional<Admin> getAdminByEmail(String email) {
        return repository.findByEmail(email);
    }

    // Update Admin
    public Optional<Admin> updateAdmin(Long id, Admin updatedAdmin) {

        return repository.findById(id).map(existingAdmin -> {

            existingAdmin.setName(updatedAdmin.getName());
            existingAdmin.setEmail(updatedAdmin.getEmail());
            existingAdmin.setPassword(updatedAdmin.getPassword());

            return repository.save(existingAdmin);
        });
    }

    // Admin Login
public Optional<Admin> login(String email, String password) {

    return repository.findByEmail(email)
            .filter(admin -> admin.getPassword().equals(password));
}

    // Delete Admin
    public boolean deleteAdmin(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
