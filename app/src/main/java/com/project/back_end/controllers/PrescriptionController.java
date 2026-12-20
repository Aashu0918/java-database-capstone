package com.project.back_end.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @GetMapping
    public String getPrescriptions() {
        return "Prescription list";
    }

    @GetMapping("/{id}")
    public String getPrescriptionById(@PathVariable Long id) {
        return "Prescription ID: " + id;
    }
}
