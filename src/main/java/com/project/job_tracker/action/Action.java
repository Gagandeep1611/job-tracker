package com.project.job_tracker.action;

import com.project.job_tracker.enums.ActionType;
import com.project.job_tracker.workflow.Workflow;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Action {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ActionType actionType;

    @Column(columnDefinition = "TEXT")
    private String payload;
    private int executionOrder;

    @ManyToOne
    @JoinColumn(name = "workflow_id")
    private Workflow workflow;
}
