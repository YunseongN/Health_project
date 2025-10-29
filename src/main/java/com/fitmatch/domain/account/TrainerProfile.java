package com.fitmatch.domain.account;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="trainer_profile")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TrainerProfile {
    @Id
    private Long accountId;
    @MapsId @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="account_id")
    private Account account;

    private String name;
    @Enumerated(EnumType.STRING) private UserProfile.Gender gender;
    private Double heightCm;
    private Double weightKg;
    private Integer age;
    private Integer careerYears;
    @Lob private String bio;
    private String imagePublicId;
    private String imageUrl;
}
