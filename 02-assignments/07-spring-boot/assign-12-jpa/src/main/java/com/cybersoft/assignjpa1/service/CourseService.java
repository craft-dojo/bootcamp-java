package com.cybersoft.assignjpa1.service;

import com.cybersoft.assignjpa1.dto.CourseDTO;
import com.cybersoft.assignjpa1.dto.StudentDTO;

import java.util.List;

public interface CourseService {

    List<CourseDTO> getCoursesByDurationGreaterThan(int hours);
    long getNumberOfCourses();
    List<StudentDTO> getStudentsByCourseId(int courseId);

}
