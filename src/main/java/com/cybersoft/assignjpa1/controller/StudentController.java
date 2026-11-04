package com.cybersoft.assignjpa1.controller;

import com.cybersoft.assignjpa1.dto.StudentDTO;
import com.cybersoft.assignjpa1.request.InsertStudentRequest;
import com.cybersoft.assignjpa1.request.UpdateStudentRequest;
import com.cybersoft.assignjpa1.response.BaseResponse;
import com.cybersoft.assignjpa1.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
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

    @PostMapping
    public ResponseEntity<BaseResponse> insertStudent(@RequestBody InsertStudentRequest request) {
        StudentDTO insertedStudent = studentService.insertStudent(request);
        BaseResponse baseResponse = BaseResponse.success(insertedStudent, "Created Successfully");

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
}
