package com.github.lgoenaga.domain.models;

import java.time.LocalDate;

public class Student {
    Long id;
    String firstName;
    String lastName;
    String email;
    LocalDate birthDate;

    public Student(Long id, String firstName, String lastName, String email, LocalDate birthDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.birthDate = birthDate;
    }

    public Student() {}
}
