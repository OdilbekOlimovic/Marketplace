package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Likedto;
import Odiljon_Olimovich.model.Like;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/like")
public class LikeController {

    @Autowired
    LikeService likeService;

    @GetMapping
    public HttpEntity<?> findAll() {
        List<Like> likes = likeService.findAll();
        return new ResponseEntity<>(likes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id) {
        Like like = likeService.findOne(id);
        return new ResponseEntity<>(like, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> save(@RequestBody Likedto likedto) {
        Result result = likeService.save(likedto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Long id, @RequestBody Likedto likedto) {
        Result result = likeService.update(likedto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id) {
        Result result = likeService.delete(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
