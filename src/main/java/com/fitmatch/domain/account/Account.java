package com.fitmatch.domain.account;

import com.fitmatch.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="account")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Account extends BaseEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true) private String username;
    @Column(nullable=false) private String password;

    @Enumerated(EnumType.STRING) @Column(nullable=false)
    private Role role;

    @Enumerated(EnumType.STRING) @Column(nullable=false)
    private Status status = Status.ACTIVE;

    public enum Status { ACTIVE, BANNED, DELETED }
}
