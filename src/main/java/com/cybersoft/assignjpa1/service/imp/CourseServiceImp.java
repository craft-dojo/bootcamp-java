package com.cybersoft.assignjpa1.service.imp;

import com.cybersoft.assignjpa1.dto.CourseDTO;
import com.cybersoft.assignjpa1.dto.StudentDTO;
import com.cybersoft.assignjpa1.repository.CourseRepository;
import com.cybersoft.assignjpa1.repository.StudentRepository;
import com.cybersoft.assignjpa1.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImp implements CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    @Autowired
    public CourseServiceImp(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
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

    public List<StudentDTO> getStudentsByCourseId(int courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new IllegalArgumentException("Course not found with id: " + courseId);
        }

        return studentRepository.findByRegistrationsCourseId(courseId)
                .stream()
                .map(StudentDTO::mapToDTO)
                .toList();
    }

}
