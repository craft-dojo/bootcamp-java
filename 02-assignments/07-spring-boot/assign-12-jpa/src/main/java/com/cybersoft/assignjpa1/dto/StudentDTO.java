package com.cybersoft.assignjpa1.dto;

import com.cybersoft.assignjpa1.entity.StudentEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
public class StudentDTO {

    private int id;
    private String name;
    private String email;
    private int age;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static StudentDTO mapToDTO(StudentEntity entity) {
        return StudentDTO
                .builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .name(entity.getName())
                .age(entity.getAge())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();

    }
}
