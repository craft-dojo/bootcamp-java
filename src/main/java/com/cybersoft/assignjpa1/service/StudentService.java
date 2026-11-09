package com.cybersoft.assignjpa1.service;

import com.cybersoft.assignjpa1.dto.CourseDTO;
import com.cybersoft.assignjpa1.dto.StudentDTO;
import com.cybersoft.assignjpa1.request.InsertStudentRequest;
import com.cybersoft.assignjpa1.request.UpdateStudentRequest;

import java.util.List;

public interface StudentService {

    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(int id);
    StudentDTO insertStudent(InsertStudentRequest request);
    StudentDTO updateStudent(int userId, UpdateStudentRequest request);
    int deleteStudent(int id);
    List<StudentDTO> getStudentsByName(String keyword);
    List<CourseDTO> getCoursesRegisterByStudentId(int userId);
    void addStudentToCourse(int studentId, int courseId);
    void removeStudentOutCourse(int studentId, int courseId);

}
