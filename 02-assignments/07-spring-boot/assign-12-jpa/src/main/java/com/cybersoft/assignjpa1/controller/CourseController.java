package com.cybersoft.assignjpa1.controller;

import com.cybersoft.assignjpa1.dto.CourseDTO;
import com.cybersoft.assignjpa1.dto.StudentDTO;
import com.cybersoft.assignjpa1.response.BaseResponse;
import com.cybersoft.assignjpa1.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse> search(@RequestParam int durationGreaterThan) {
        List<CourseDTO> courses = courseService.getCoursesByDurationGreaterThan(durationGreaterThan);

        BaseResponse baseResponse = BaseResponse.success(courses);
        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/count")
    public ResponseEntity<BaseResponse> getNumbersOfCourses() {
        long count = courseService.getNumberOfCourses();

        BaseResponse baseResponse = BaseResponse.success(count);
        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/{courseId}/students")
    public ResponseEntity<BaseResponse> getStudentsRegisteredByCourseId(@PathVariable int courseId) {
        List<StudentDTO> students = courseService.getStudentsByCourseId(courseId);

        BaseResponse baseResponse = BaseResponse.success(students);
        return ResponseEntity.ok(baseResponse);
    }
}
