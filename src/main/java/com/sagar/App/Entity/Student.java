package com.sagar.App.Entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String StudId;
    private String StudName;
    private Gender Gender;
    private int Age;
    private String Address;
}
