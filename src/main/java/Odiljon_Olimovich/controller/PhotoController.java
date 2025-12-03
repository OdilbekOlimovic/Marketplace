package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Photodto;
import Odiljon_Olimovich.model.Photo;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/photo")
public class PhotoController {


    @Autowired
    PhotoService photoService;


    @GetMapping
    public HttpEntity<?> findAll() {
        List<Photo> photos = (List<Photo>) photoService.findAll();
        return new ResponseEntity<>(photos, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Integer id) {
        Photo photo = photoService.findById(id);
        return new ResponseEntity<>(photo, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> save(@RequestBody Photodto photodto) {
        Result result = photoService.save(photodto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Integer id, @RequestBody Photodto photodto) {
        Result result = photoService.update(photodto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Integer id) {
        Result result = photoService.delete(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
