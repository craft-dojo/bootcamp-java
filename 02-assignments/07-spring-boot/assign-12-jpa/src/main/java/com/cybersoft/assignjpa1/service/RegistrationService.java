package com.cybersoft.assignjpa1.service;

import com.cybersoft.assignjpa1.dto.RegistrationDTO;

import java.util.List;

public interface RegistrationService {

    RegistrationDTO registerStudentToCourses(int studentId, List<Integer> coursesId);
}
