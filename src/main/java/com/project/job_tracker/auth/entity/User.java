package com.project.job_tracker.auth.entity;

import com.project.job_tracker.enums.RoleType;
import com.project.job_tracker.workflow.Workflow;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(unique = true, nullable = false)
    private String email;
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private List<RoleType> roles;

    private LocalDateTime createdAt;
    private boolean active;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Workflow> workflows;

    public User(){}
    public User(String email, String password, List<RoleType> roles, LocalDateTime createdAt, boolean active, List<Workflow> workflows) {
        this.email = email;
        this.password = password;
        this.roles = roles;
        this.createdAt = createdAt;
        this.active = active;
        this.workflows = workflows;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", email='" + email + '\'' +
                ", roles=" + roles +
                ", createdAt=" + createdAt +
                ", active=" + active +
                ", workflows=" + workflows +
                '}';
    }
}
