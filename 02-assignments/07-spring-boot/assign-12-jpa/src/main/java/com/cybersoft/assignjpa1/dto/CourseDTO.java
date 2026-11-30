package com.cybersoft.assignjpa1.dto;

import com.cybersoft.assignjpa1.entity.CourseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
public class CourseDTO {

    private int id;
    private String title;
    private int duration;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static CourseDTO mapToDTO(CourseEntity entity) {
        return CourseDTO
                .builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .duration(entity.getDuration())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
