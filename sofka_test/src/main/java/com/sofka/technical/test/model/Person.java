package com.sofka.technical.test.model;

import com.sofka.technical.test.model.types.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@NoArgsConstructor
@AllArgsConstructor
@Data
@MappedSuperclass
public abstract class Person  implements Serializable {

    @Column(unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;
    private int age;
    private String identification;
    private String address;
    private String phone;
}
