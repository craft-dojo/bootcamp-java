package com.cybersoft.assignjpa1.service.imp;

import com.cybersoft.assignjpa1.dto.CourseDTO;
import com.cybersoft.assignjpa1.dto.StudentDTO;
import com.cybersoft.assignjpa1.entity.CourseEntity;
import com.cybersoft.assignjpa1.entity.RegistrationEntity;
import com.cybersoft.assignjpa1.entity.StudentEntity;
import com.cybersoft.assignjpa1.repository.CourseRepository;
import com.cybersoft.assignjpa1.repository.RegistrationRepository;
import com.cybersoft.assignjpa1.repository.StudentRepository;
import com.cybersoft.assignjpa1.request.InsertStudentRequest;
import com.cybersoft.assignjpa1.request.UpdateStudentRequest;
import com.cybersoft.assignjpa1.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImp implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final RegistrationRepository registrationRepository;

    @Autowired
    public StudentServiceImp(StudentRepository studentRepository, CourseRepository courseRepository,
                             RegistrationRepository registrationRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.registrationRepository = registrationRepository;
    }

    @Override
    public StudentDTO getStudentById(int id) {
        return studentRepository
                .findById(id)
                .map(StudentDTO::mapToDTO)
                .orElse(null);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return studentRepository
                .findAll()
                .stream()
                .map(StudentDTO::mapToDTO)
                .toList();
    }

    @Override
    public StudentDTO insertStudent(InsertStudentRequest request) {
        String email = request.getEmail().trim();
        String name = request.getName().trim();
        int age = request.getAge();

        StudentEntity studentExisting = studentRepository.findByEmail(email);

        if (studentExisting != null) {
            throw new IllegalArgumentException("Email student already exists");
        }

        StudentEntity newStudent = StudentEntity
                .builder()
                .email(email)
                .name(name)
                .age(age)
                .build();

        StudentEntity studentInserted = studentRepository.save(newStudent);

        return StudentDTO.mapToDTO(studentInserted);
    }

    @Override
    public void addStudentToCourse(int studentId, int courseId) {

        StudentEntity studentExisting = studentRepository
                .findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student is not found"));

        CourseEntity courseEntity = courseRepository
                .findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        RegistrationEntity registerEntity = RegistrationEntity
                .builder()
                .course(courseEntity)
                .student(studentExisting)
                .build();
        studentExisting.addRegistration(registerEntity);
        studentRepository.save(studentExisting);
    }

    @Override
    public StudentDTO updateStudent(int userId, UpdateStudentRequest request) {

        StudentEntity student = studentRepository
                .findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + userId));

        String email = request.getEmail().trim().isEmpty() ? student.getEmail() : request.getEmail().trim();
        String name = request.getName().trim().isEmpty() ? student.getName() : request.getName().trim();
        int age = request.getAge();

        if (!email.equals(student.getEmail()) && studentRepository.findByEmail(email) != null) {
            throw new IllegalArgumentException("Email student already exists");
        }

        StudentEntity updatedStudent = StudentEntity
                .builder()
                .id(userId)
                .email(email)
                .name(name)
                .age(age)
                .build();

        StudentEntity studentUpdated = studentRepository.save(updatedStudent);
        return StudentDTO.mapToDTO(studentUpdated);
    }

    @Override
    public int deleteStudent(int id) {
        studentRepository.deleteById(id);
        return id;
    }

    @Override
    public List<StudentDTO> getStudentsByName(String keyword) {
        return studentRepository
                .findByNameContaining(keyword)
                .stream()
                .map(StudentDTO::mapToDTO)
                .toList();
    }

    @Override
    public List<CourseDTO> getCoursesRegisterByStudentId(int studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new IllegalArgumentException("Student not found with id: " + studentId);
        }

        return courseRepository
                .findByRegistrationsStudentId(studentId)
                .stream()
                .map(CourseDTO::mapToDTO)
                .toList();
    }

    @Override
    public void removeStudentOutCourse(int studentId, int courseId) {
        StudentEntity studentExisting = studentRepository
                .findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student is not found"));

        CourseEntity courseEntity = courseRepository
                .findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        RegistrationEntity registrationEntity = studentExisting
                .getRegistrations()
                .stream()
                .filter(register -> register.getCourse().equals(courseEntity))
                .findFirst()
                .orElse(null);

        studentExisting.removeRegistration(registrationEntity);
        studentRepository.save(studentExisting);
    }
}
