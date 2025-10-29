package com.fitmatch.domain.plan;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Table(name="plan_day",
        uniqueConstraints=@UniqueConstraint(name="uq_plan_day", columnNames={"plan_week_id","date"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlanDay {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="plan_week_id")
    private PlanWeek planWeek;

    @Column(name="date", nullable=false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private Status status; // O / PARTIAL / X
    public enum Status { O, PARTIAL, X }

    @Enumerated(EnumType.STRING)
    private Color statusColor; // BLUE / GREEN / RED
    public enum Color { BLUE, GREEN, RED }
}
