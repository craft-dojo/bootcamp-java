package com.cybersoft.json.q1.repository;

import com.cybersoft.json.q1.model.Camera;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CameraRepository {

    private static final List<Camera> mockData = new ArrayList<Camera>();

    public CameraRepository() {
        Camera camera1 = new Camera();
        camera1.setId("camera-1");
        camera1.setName("Camera IP 360 Độ 3MP IMOU TA32CP-L");
        camera1.setOriginalPrice(new BigDecimal("650000"));
        camera1.setRating(4.9);
        camera1.setDiscount(0.27);
        camera1.setThumbnail("https://image-camera-1.png");
        camera1.setSold(142900);

        Camera camera2 = new Camera();
        camera2.setId("camera-2");
        camera2.setName("Camera IP 360 Độ 2MP TP-Link Tapo C200C");
        camera2.setOriginalPrice(new BigDecimal("490000"));
        camera2.setRating(5.0);
        camera2.setDiscount(0.2);
        camera2.setThumbnail("https://image-camera-2.png");
        camera2.setSold(264000);

        mockData.add(camera1);
        mockData.add(camera2);
    }

    public List<Camera> findAdd() {
        return List.copyOf(mockData);
    }
}
