package com.palakkal.blogapi.comments;

import com.palakkal.blogapi.articles.ArticleEntity;
import com.palakkal.blogapi.commons.BaseEntity;
import com.palakkal.blogapi.users.UserEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity(name = "comments")
public class CommentEntity extends BaseEntity {

    @Column(nullable = false, length = 100)
    String title;
    
    @Column(length = 1000)
    String body;

    @ManyToOne
    UserEntity author;

    @ManyToOne
    ArticleEntity article;

}