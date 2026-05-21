package com.palakkal.blogapi.articles;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/articles")
public class ArticlesController {

    @GetMapping
    public ResponseEntity<String> getArticles() {
        return ResponseEntity.ok("Articles endpoint");
    }

    @GetMapping("/private")
    public ResponseEntity<String> getPrivateArticles(@AuthenticationPrincipal Integer userID) {
        return ResponseEntity.ok("Private Articles endpoint: " + userID);
    }
}
