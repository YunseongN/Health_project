package com.fitmatch.domain.plan;

import com.fitmatch.common.BaseEntity;
import com.fitmatch.domain.match.Match;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Table(name="plan_week",
        uniqueConstraints=@UniqueConstraint(name="uq_plan_week", columnNames={"match_id","week_start_date"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlanWeek extends BaseEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="match_id")
    private Match match;

    @Column(name="week_start_date", nullable=false)
    private LocalDate weekStartDate;

    private String note;
}
