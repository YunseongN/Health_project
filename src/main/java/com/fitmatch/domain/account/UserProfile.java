package com.fitmatch.domain.account;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="user_profile")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserProfile {
    @Id
    private Long accountId;
    @MapsId @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="account_id")
    private Account account;

    private String name;
    @Enumerated(EnumType.STRING) private Gender gender;
    public enum Gender { M, F, OTHER }
    private Double heightCm;
    private Double weightKg;
    private Integer age;
    @Enumerated(EnumType.STRING) private Activity activityLevel;
    public enum Activity { LOW, MED, HIGH }
    @Lob private String bio;
    private String imagePublicId;
    private String imageUrl;
    private boolean isPublic = true;
}
