package com.sofka.technical.test.model;

import jakarta.persistence.*;

import lombok.*;
import org.hibernate.annotations.UuidGenerator;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "client", uniqueConstraints = {
        @UniqueConstraint(columnNames = "clientId")
})
public class Client extends Person {

    @Id
    @UuidGenerator
    @Column(name = "client_id")
    private String id;

    private String password;

    @Builder.Default
    private boolean state= true;
}
