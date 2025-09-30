package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;

@Entity
@Table(name = "post")
@NoArgsConstructor
@Getter
@Setter
public class Post {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer postId;


    @Column( name ="post_title", length= 100 , nullable = false)
    private String title;


    @Column(  length= 10000 , nullable = false)
    private String content;

    private String imageName;

    private Date addedDate;

    // Many Posts -> One Category
    @ManyToOne
    @JoinColumn(name= "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name= "user_id")
    private User user;

    @OneToMany(mappedBy = "post" , cascade = CascadeType.ALL )
    private Set<Comment> comments = new HashSet<>();

}
