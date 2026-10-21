package com.cybersoft.json.q2.repository;

import com.cybersoft.json.q2.model.Phone;
import com.cybersoft.json.q2.model.PhoneVersion;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PhoneRepository {

    private static final List<Phone> mockData = new ArrayList<>();

    public PhoneRepository() {
        PhoneVersion phone1V1 = new PhoneVersion();
        phone1V1.setId("phone-1-v-1");
        phone1V1.setName("Gray");
        phone1V1.setThumbnail("https://phone-1-version-1.jpg");
        phone1V1.setOriginalPrice(new BigDecimal("5250000"));

        Phone phone1 = new Phone();
        phone1.setId("phone-1");
        phone1.setDiscount(0.2);
        phone1.setRating(4.9);
        phone1.setName("Điện thoại TECNO Pova 6 - RAM 8+8GB - 256GB");
        phone1.setThumbnail("https://phone-1.jpg");
        phone1.setImages(List.of(
                "https://phone-1-image-1.jpg",
                "https://phone-1-image-2.jpg",
                "https://phone-1-image-3.jpg"));
        phone1.setOriginalPrice(new BigDecimal("5430000"));
        phone1.setVersions(List.of(phone1V1));

        mockData.add(phone1);
    }

    public Phone findById(String id) {
        return mockData
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
