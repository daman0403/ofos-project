package com.example.ofos.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "profiles")
@Data
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String phone;
    private String gender;
    private String avatarUrl; // optional URL to profile image

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    @JsonIgnore // avoid nested user when serializing profile (optional)
    private User user;
}