package com.said.simplified_transaction_system.infrastructure.entities;

import com.said.simplified_transaction_system.infrastructure.enums.UserType;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Nonnull
    private String firstName;
    @Nonnull
    private String lastName;
    private String fullName;
    @Column(unique = true, nullable = false)
    private String cpfCnpj;
    @Column(unique = true, nullable = false)
    private String email;
    @Nonnull
    private String password;
    @Nonnull
    @Enumerated(EnumType.STRING)
    private UserType userType;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Wallet wallet;

    @PrePersist
    void prePersist() {
        this.fullName = this.firstName + " " + this.lastName;
    }

}
