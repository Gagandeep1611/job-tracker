package com.project.job_tracker.workflow;

import com.project.job_tracker.action.ActionResponse;
import com.project.job_tracker.enums.TriggerType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

//DTO
@Getter
@Setter
public class WorkflowResponse {

    private String name;
    private TriggerType triggerType;

    private String cronExpression;
    private String eventName;
    private Boolean active;
    private LocalDateTime nextExecutionTime;
    private List<ActionResponse> actions;

}
