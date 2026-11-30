package com.cybersoft.assignjpa1.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStudentRequest {

    private String name;
    private String email;
    private int age;

}
