package com.cybersoft.assignjpa1.service.imp;

import com.cybersoft.assignjpa1.dto.CourseDTO;
import com.cybersoft.assignjpa1.repository.CourseRepository;
import com.cybersoft.assignjpa1.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImp implements CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseServiceImp(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseDTO> getCoursesByDurationGreaterThan(int hours) {
        return courseRepository
                .findByDurationGreaterThan(hours)
                .stream()
                .map(CourseDTO::mapToDTO)
                .toList();
    }

    @Override
    public long getNumberOfCourses() {
        return courseRepository.count();
    }
}
