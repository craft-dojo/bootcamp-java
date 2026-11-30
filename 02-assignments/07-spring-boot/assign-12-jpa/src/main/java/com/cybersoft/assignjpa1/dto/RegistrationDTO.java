package com.cybersoft.assignjpa1.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class RegistrationDTO {

    private int studentId;
    private List<Integer> courseIds;

}
