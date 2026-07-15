package com.jsh.workout.exercise.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Exercise {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 30)
    private String category;

    @Column(length = 30)
    private String targetMuscle;

    public Exercise(String name, String category, String targetMuscle){
        this.name = name;
        this.category = category;
        this.targetMuscle = targetMuscle;
    }

    public void update(String name, String category, String targetMuscle){
        this.name = name;
        this.category = category;
        this.targetMuscle = targetMuscle;
    }
}
