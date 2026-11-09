package com.cybersoft.assignjpa1.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class InsertRegistrationRequest {

    private List<Integer> courseIds;

}
