package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.CommentLikedto;
import Odiljon_Olimovich.model.CommentLike;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.CommentLikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commentlike")
public class CommentLikeController {


    @Autowired
    CommentLikeService commentLikeService;


    @GetMapping
    public HttpEntity<?> findAll() {
        List<CommentLike> commentLikeList = commentLikeService.getCommentLikes();
        return new ResponseEntity<>(commentLikeList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id) {
        CommentLike commentLike = commentLikeService.getCommentLike(id);
        return new ResponseEntity<>(commentLike, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> save(@RequestBody CommentLikedto commentLikedto) {
        Result result = commentLikeService.addCommentLike(commentLikedto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Long id, @RequestBody CommentLikedto commentLikedto) {
        Result result = commentLikeService.updateCommentLike(commentLikedto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id) {
        Result result = commentLikeService.deleteCommentLike(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
