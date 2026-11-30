package com.cybersoft.assignjpa1.service.imp;

import com.cybersoft.assignjpa1.dto.RegistrationDTO;
import com.cybersoft.assignjpa1.entity.CourseEntity;
import com.cybersoft.assignjpa1.entity.RegistrationEntity;
import com.cybersoft.assignjpa1.entity.StudentEntity;
import com.cybersoft.assignjpa1.repository.CourseRepository;
import com.cybersoft.assignjpa1.repository.StudentRepository;
import com.cybersoft.assignjpa1.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationServiceImp implements RegistrationService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public RegistrationServiceImp(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public RegistrationDTO registerStudentToCourses(int studentId, List<Integer> coursesId) {
        StudentEntity student = studentRepository
                .findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));

        List<CourseEntity> courses = courseRepository.findAllById(coursesId);
        if (courses.isEmpty()) {
            throw new RuntimeException("No valid courses found for the provided IDs");
        }

        courses.forEach(course -> {
            RegistrationEntity registrationEntity = RegistrationEntity
                    .builder()
                    .course(course)
                    .student(student)
                    .build();
            student.addRegistration(registrationEntity);
        });

        studentRepository.save(student);

        return RegistrationDTO
                .builder()
                .studentId(studentId)
                .courseIds(coursesId)
                .build();
    }

}
