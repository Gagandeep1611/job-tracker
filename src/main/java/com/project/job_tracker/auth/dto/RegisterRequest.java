package com.project.job_tracker.auth.dto;

import com.project.job_tracker.enums.RoleType;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class RegisterRequest {

    private String email;
    private String password;

    private List<RoleType> role;
}
