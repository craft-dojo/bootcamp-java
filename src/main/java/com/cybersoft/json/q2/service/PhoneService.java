package com.cybersoft.json.q2.service;

import com.cybersoft.json.q2.dto.PhoneResponseDTO;
import com.cybersoft.json.q2.model.Phone;
import com.cybersoft.json.q2.repository.PhoneRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PhoneService {

    private final PhoneRepository phoneRepository;

    public PhoneService(PhoneRepository phoneRepository) {
        this.phoneRepository = phoneRepository;
    }

    public PhoneResponseDTO getByID(String id) {
         Phone phone = phoneRepository.findById(id);

         return PhoneService.toDTO(phone);
    }

    private static PhoneResponseDTO toDTO(Phone phone) {
        PhoneResponseDTO resDTO = new PhoneResponseDTO();

        resDTO.setId(phone.getId());
        resDTO.setName(phone.getName());
        resDTO.setOriginalPrice(phone.getOriginalPrice());
        resDTO.setImages(phone.getImages());
        resDTO.setDiscount(phone.getDiscount());
        resDTO.setRating(phone.getRating());
        resDTO.setThumbnail(phone.getThumbnail());
        resDTO.setImages(phone.getImages());
        resDTO.setVersions(phone.getVersions());
        resDTO.setPrice(phone.getOriginalPrice().multiply(BigDecimal.valueOf(1 - phone.getDiscount())));

        return resDTO;
    }
}
