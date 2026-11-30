package com.cybersoft.json.q1.service;

import com.cybersoft.json.q1.dto.CameraResponseDTO;
import com.cybersoft.json.q1.model.Camera;
import com.cybersoft.json.q1.repository.CameraRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CameraService {

    private final CameraRepository cameraRepository;

    public CameraService(CameraRepository cameraRepository) {
        this.cameraRepository = cameraRepository;
    }

    public List<CameraResponseDTO> getAll() {
        return CameraService.toDTO(cameraRepository.findAdd());
    }

    private static CameraResponseDTO toDTO(Camera camera) {
        CameraResponseDTO resDTO = new CameraResponseDTO();

        BigDecimal priceDiscount = camera.getOriginalPrice().multiply(BigDecimal.valueOf(1 - camera.getDiscount()));

        resDTO.setId(camera.getId());
        resDTO.setName(camera.getName());
        resDTO.setOriginalPrice(camera.getOriginalPrice());
        resDTO.setDiscount(camera.getDiscount());
        resDTO.setRating(camera.getRating());
        resDTO.setPrice(priceDiscount);
        resDTO.setThumbnail(camera.getThumbnail());
        resDTO.setSold(camera.getSold());

        return resDTO;
    }

    private static List<CameraResponseDTO> toDTO(List<Camera> cameras) {
        return cameras
                .stream()
                .map(p -> CameraService.toDTO(p))
                .toList();
    }
}
