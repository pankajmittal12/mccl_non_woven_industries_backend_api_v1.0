
package com.mcclnonwovenindustries.backend.controller;

import com.mcclnonwovenindustries.backend.entity.Admin;
import com.mcclnonwovenindustries.backend.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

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
    public ResponseEntity<?> saveAdmin(@RequestBody Admin admin) {
        try {
            Admin savedAdmin = service.saveAdmin(admin);

            return ResponseEntity.ok(
                    Map.of(
                            "id", savedAdmin.getId(),
                            "name", savedAdmin.getName(),
                            "email", savedAdmin.getEmail(),
                            "role", savedAdmin.getRole()
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // Get All Admins
    @GetMapping
    public ResponseEntity<List<AdminLoginResponse>> getAllAdmins() {

        List<AdminLoginResponse> admins = service.getAllAdmins()
                .stream()
                .map(admin -> new AdminLoginResponse(
                        admin.getId(),
                        admin.getName(),
                        admin.getEmail(),
                        admin.getRole()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(admins);
    }

    // Get Admin By ID
    @GetMapping("/{id}")
    public ResponseEntity<AdminLoginResponse> getAdminById(
            @PathVariable Long id) {

        return service.getAdminById(id)
                .map(admin -> ResponseEntity.ok(
                        new AdminLoginResponse(
                                admin.getId(),
                                admin.getName(),
                                admin.getEmail(),
                                admin.getRole()
                        )
                ))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get Admin By Email
    @GetMapping("/email/{email}")
    public ResponseEntity<AdminLoginResponse> getAdminByEmail(
            @PathVariable String email) {

        return service.getAdminByEmail(email)
                .map(admin -> ResponseEntity.ok(
                        new AdminLoginResponse(
                                admin.getId(),
                                admin.getName(),
                                admin.getEmail(),
                                admin.getRole()
                        )
                ))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Admin Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Optional<Admin> adminOptional = service.login(
                request.getEmail(),
                request.getPassword()
        );

        if (adminOptional.isEmpty()) {
            return ResponseEntity.status(401)
                    .body("Invalid email or password");
        }

        Admin admin = adminOptional.get();

        return ResponseEntity.ok(
                new AdminLoginResponse(
                        admin.getId(),
                        admin.getName(),
                        admin.getEmail(),
                        admin.getRole()
                )
        );
    }

    // Update Admin
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAdmin(
            @PathVariable Long id,
            @RequestBody Admin updatedAdmin) {

        return service.updateAdmin(id, updatedAdmin)
                .map(admin -> ResponseEntity.ok(
                        new AdminLoginResponse(
                                admin.getId(),
                                admin.getName(),
                                admin.getEmail(),
                                admin.getRole()
                        )
                ))
                .orElseGet(() -> ResponseEntity.notFound().build());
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
