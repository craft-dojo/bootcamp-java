package com.cybersoft.assignjpa1.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "students")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;
    private int age;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    @Builder.Default
    private List<RegistrationEntity> registrations = new ArrayList<>();

    public void addRegistration(RegistrationEntity registration) {
        this.registrations.add(registration);
        registration.setStudent(this);
    }

    public void removeRegistration(RegistrationEntity registration) {
        this.registrations.remove(this);
        registration.setCourse(null);
        registration.setStudent(null);
    }

}
