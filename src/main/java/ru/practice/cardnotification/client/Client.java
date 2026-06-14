package ru.practice.cardnotification.client;

import java.time.LocalDate;

public class Client {

    private Long id;
    private String fullName;
    private String email;
    private LocalDate birthDate;

    public Client(Long id,
                  String fullName,
                  String email,
                  LocalDate birthDate) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.birthDate = birthDate;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }
}