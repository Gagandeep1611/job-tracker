package com.project.job_tracker.action;

import com.project.job_tracker.enums.ActionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class ActionResponse {

    private ActionType actionType;
    private Integer executionOrder;
}
