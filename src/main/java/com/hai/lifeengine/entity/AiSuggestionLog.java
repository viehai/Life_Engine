package com.hai.lifeengine.entity;

import com.hai.lifeengine.domain.AiSuggestionType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "ai_suggestion_log")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AiSuggestionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AiSuggestionType type;

    @Column(columnDefinition = "TEXT")
    private String promptSnapshot;

    @Column(columnDefinition = "TEXT")
    private String aiResponseSnapshot;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
