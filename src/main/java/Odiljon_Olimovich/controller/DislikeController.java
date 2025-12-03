package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Dislikedto;
import Odiljon_Olimovich.model.Dislike;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.DislikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dislike")
public class DislikeController {

    @Autowired
    DislikeService dislikeService;


    @GetMapping
    public HttpEntity<?> findAllDislikes() {
        List<Dislike> dislikeList = dislikeService.getDislikes();
        return new ResponseEntity<>(dislikeList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findDislike(@PathVariable Long id) {
        Dislike dislike = dislikeService.getDislike(id);
        return new ResponseEntity<>(dislike, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> createDislike(@RequestBody Dislikedto dislikedto) {
        Result result = dislikeService.createDislike(dislikedto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> updateDislike(@RequestBody Dislikedto dislikedto, @PathVariable Long id) {
        Result result = dislikeService.updateDislike(dislikedto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> deleteDislike(@PathVariable Long id) {
        Result result = dislikeService.deleteDislike(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
