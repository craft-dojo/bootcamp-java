package com.cybersoft.json.q1.controller;

import com.cybersoft.json.q1.dto.CameraResponseDTO;
import com.cybersoft.json.q1.service.CameraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/q1/products")
public class CameraController {

    private CameraService cameraService;

    public CameraController(CameraService cameraService) {
        this.cameraService = cameraService;
    }

    @GetMapping
    public ResponseEntity<List<CameraResponseDTO>> findAll() {
        List<CameraResponseDTO> data = cameraService.getAll();

        return ResponseEntity.ok(data);
    }
}
