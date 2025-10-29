package com.fitmatch.domain.plan;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="plan_item")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlanItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="plan_day_id")
    private PlanDay planDay;

    @Enumerated(EnumType.STRING) @Column(nullable=false)
    private Type type; // DIET/WORKOUT
    public enum Type { DIET, WORKOUT }

    private String title;
    @Lob private String description;
    private Integer kcal;

    @Column(columnDefinition="json")
    private String targetJson;
}
