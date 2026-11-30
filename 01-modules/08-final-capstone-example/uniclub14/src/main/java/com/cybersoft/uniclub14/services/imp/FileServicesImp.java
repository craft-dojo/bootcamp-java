package com.cybersoft.uniclub14.services.imp;

import com.cybersoft.uniclub14.services.FileServices;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileServicesImp implements FileServices {

    @Value("${file.path}")
    private String uploadPath;

    @Override
    public void saveFile(MultipartFile file) {
        Path path = Paths.get(uploadPath);

        if (!Files.exists(path)) {
            try {
                Files.createDirectories(path);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        try {
            Files.copy(
                    file.getInputStream(),
                    path.resolve(file.getOriginalFilename()),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
