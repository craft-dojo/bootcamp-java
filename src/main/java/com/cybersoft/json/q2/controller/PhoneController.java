package com.cybersoft.json.q2.controller;

import com.cybersoft.json.q2.dto.PhoneResponseDTO;
import com.cybersoft.json.q2.service.PhoneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/q2/products")
public class PhoneController {

    private final PhoneService phoneService;

    public PhoneController(PhoneService phoneService) {
        this.phoneService = phoneService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<PhoneResponseDTO> getByID(@PathVariable String id) {
        return ResponseEntity.ok(phoneService.getByID(id));
    }
}
