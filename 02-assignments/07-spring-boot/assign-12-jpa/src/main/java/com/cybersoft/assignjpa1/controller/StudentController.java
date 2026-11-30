package com.cybersoft.assignjpa1.controller;

import com.cybersoft.assignjpa1.dto.CourseDTO;
import com.cybersoft.assignjpa1.dto.RegistrationDTO;
import com.cybersoft.assignjpa1.dto.StudentDTO;
import com.cybersoft.assignjpa1.request.InsertRegistrationRequest;
import com.cybersoft.assignjpa1.request.InsertStudentRequest;
import com.cybersoft.assignjpa1.request.UpdateStudentRequest;
import com.cybersoft.assignjpa1.response.BaseResponse;
import com.cybersoft.assignjpa1.service.RegistrationService;
import com.cybersoft.assignjpa1.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    private final RegistrationService registrationService;

    @Autowired
    public StudentController(StudentService studentService, RegistrationService registrationService) {
        this.studentService = studentService;
        this.registrationService = registrationService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse> getAllStudents() {
        List<StudentDTO> students = studentService.getAllStudents();

        BaseResponse baseResponse = BaseResponse.success(students);

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse> getStudentById(@PathVariable int id) {
        StudentDTO student = studentService.getStudentById(id);
        BaseResponse baseResponse = BaseResponse.success(student);

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/search")
    public ResponseEntity<BaseResponse> search(@RequestParam String name) {
        List<StudentDTO> students = studentService.getStudentsByName(name);
        BaseResponse baseResponse = BaseResponse.success(students);

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<BaseResponse> getCourseRegisterByStudentId(@PathVariable int id) {
        List<CourseDTO> courses = studentService.getCoursesRegisterByStudentId(id);

        BaseResponse baseResponse = BaseResponse.success(courses);

        return ResponseEntity.ok(baseResponse);
    }

    @PostMapping
    public ResponseEntity<BaseResponse> insertStudent(@RequestBody InsertStudentRequest request) {
        StudentDTO insertedStudent = studentService.insertStudent(request);
        BaseResponse baseResponse = BaseResponse.success(insertedStudent, "Created Successfully");

        return ResponseEntity.ok(baseResponse);
    }

    @PostMapping("/{id}/courses")
    public ResponseEntity<BaseResponse> insertNewCourse(@PathVariable int id,
                                                        @RequestBody InsertRegistrationRequest request) {

        List<Integer> courseIds = request.getCourseIds();
        RegistrationDTO dto = registrationService.registerStudentToCourses(id, courseIds);

        BaseResponse baseResponse = BaseResponse.success(dto, "Register coursers successfully");
        return ResponseEntity.ok(baseResponse);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<BaseResponse> addStudentInToCourse(@PathVariable int studentId, @PathVariable int courseId) {
        studentService.addStudentToCourse(studentId, courseId);
        BaseResponse baseResponse = BaseResponse.success(null, "Registered new course successful");

        return ResponseEntity.ok(baseResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse> updateStudent(@PathVariable int id, @RequestBody UpdateStudentRequest request) {
        StudentDTO updatedStudent = studentService.updateStudent(id, request);
        BaseResponse baseResponse = BaseResponse.success(updatedStudent, "Updated Successfully");

        return ResponseEntity.ok(baseResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse> deleteStudent(@PathVariable int id) {
        int studentIdDeleted = studentService.deleteStudent(id);
        BaseResponse baseResponse = BaseResponse.success(studentIdDeleted, "Deleted Successfully");

        return ResponseEntity.ok(baseResponse);
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<BaseResponse> removeStudentOutCourse(@PathVariable int studentId, @PathVariable int courseId) {
        studentService.removeStudentOutCourse(studentId, courseId);
        BaseResponse baseResponse = BaseResponse.success(null, "Unsubscription student out of course successfully");

        return ResponseEntity.ok(baseResponse);
    }
}
