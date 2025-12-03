package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Commentdto;
import Odiljon_Olimovich.model.Comment;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {


    @Autowired
    CommentService commentService;


    @GetMapping
    public HttpEntity<?> findAll(){
        List<Comment> commentList = commentService.findall();
        return new ResponseEntity<>(commentList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id){
        Comment comment = commentService.findById(id);
        return new ResponseEntity<>(comment, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> save(@RequestBody Commentdto commentdto){
        Result result = commentService.save(commentdto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@RequestBody Commentdto commentdto, @PathVariable Long id){
        Result result = commentService.update(commentdto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id){
        Result result = commentService.delete(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
