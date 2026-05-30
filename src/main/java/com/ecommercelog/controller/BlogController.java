package com.ecommercelog.controller;

import com.ecommercelog.model.Article;
import com.ecommercelog.model.Comment;
import com.ecommercelog.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @GetMapping
    public List<Article> getAllArticles() {
        return blogService.getAllArticles();
    }

    @PostMapping
    public Article createArticle(@RequestBody Article article) {
        return blogService.createArticle(article);
    }

    @PostMapping("/{id}/comments")
    public Comment addComment(@PathVariable Long id, @RequestBody Comment comment) {
        return blogService.addCommentToArticle(id, comment);
    }
}
