package com.fitmatch.domain.match;

import com.fitmatch.common.BaseEntity;
import com.fitmatch.domain.account.Account;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="match")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Match extends BaseEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id")
    private Account user;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="trainer_id")
    private Account trainer;

    @Enumerated(EnumType.STRING) @Column(nullable=false)
    private Status status = Status.PENDING;
    public enum Status { PENDING, ACTIVE, ENDED, REJECTED, BLOCKED }

    private LocalDateTime requestedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime endedAt;
    private String endReason;
}
