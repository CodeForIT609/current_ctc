package com.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "call_requests")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CallRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Conversation conversation;

    @ManyToOne(optional = false)
    private User requestedBy;

    @Column(nullable = false)
    private boolean approved;
}
