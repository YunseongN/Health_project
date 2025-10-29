package com.fitmatch.domain.plan;

import com.fitmatch.domain.account.Account;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="plan_check")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlanCheck {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="plan_item_id")
    private PlanItem planItem;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id")
    private com.fitmatch.domain.account.Account user;

    private boolean checked;
    private LocalDateTime checkedAt;
    private LocalDateTime editableUntil;
}
