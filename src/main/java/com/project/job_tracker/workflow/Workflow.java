package com.project.job_tracker.workflow;

import com.project.job_tracker.action.Action;
import com.project.job_tracker.auth.entity.User;
import com.project.job_tracker.enums.TriggerType;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;


import java.util.List;


@Entity
@Getter
@Setter
public class Workflow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Enumerated(EnumType.STRING)
    private TriggerType triggerType;
    private String cronExpression;
    private String eventName;

    @OneToMany(mappedBy = "workflow", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Action> actions;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
