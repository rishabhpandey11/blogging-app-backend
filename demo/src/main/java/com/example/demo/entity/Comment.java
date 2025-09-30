package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Setter
@Getter
@Table(name ="comments")
public class Comment {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int Id;

    private String content;

    @ManyToOne
    private Post post;


}
