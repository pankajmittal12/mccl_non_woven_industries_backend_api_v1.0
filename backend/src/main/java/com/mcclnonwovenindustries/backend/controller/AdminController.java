package com.mcclnonwovenindustries.backend.controller;

import com.mcclnonwovenindustries.backend.entity.Admin;
import com.mcclnonwovenindustries.backend.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    // Create Admin
    @PostMapping
    public ResponseEntity<Admin> saveAdmin(@RequestBody Admin admin) {
        return ResponseEntity.ok(service.saveAdmin(admin));
    }

    // Get All Admins
    @GetMapping
    public ResponseEntity<List<Admin>> getAllAdmins() {
        return ResponseEntity.ok(service.getAllAdmins());
    }

    // Get Admin By ID
    @GetMapping("/{id}")
    public ResponseEntity<Admin> getAdminById(@PathVariable Long id) {

        return service.getAdminById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get Admin By Email
    @GetMapping("/email/{email}")
    public ResponseEntity<Admin> getAdminByEmail(
            @PathVariable String email) {

        return service.getAdminByEmail(email)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update Admin
    @PutMapping("/{id}")
    public ResponseEntity<Admin> updateAdmin(
            @PathVariable Long id,
            @RequestBody Admin updatedAdmin) {

        return service.updateAdmin(id, updatedAdmin)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

   @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) {

    return service.login(request.getEmail(), request.getPassword())
            .<ResponseEntity<?>>map(admin -> ResponseEntity.ok(
                    new AdminLoginResponse(
                            admin.getId(),
                            admin.getName(),
                            admin.getEmail(),
                            admin.getRole()
                    )
            ))
            .orElseGet(() -> ResponseEntity.status(401)
                    .body("Invalid email or password"));
}

    // Delete Admin
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Long id) {

        if (service.deleteAdmin(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
