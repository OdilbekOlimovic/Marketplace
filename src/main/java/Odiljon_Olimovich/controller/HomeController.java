package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Homedto;
import Odiljon_Olimovich.model.Home;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/home")
public class HomeController {


    @Autowired
    HomeService homeService;


    @GetMapping
    public HttpEntity<?> home() {
        List<Home> homeList = homeService.getHomes();
        return new ResponseEntity<>(homeList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> getHome(@PathVariable Long id) {
        Home home = homeService.getHome(id);
        return new ResponseEntity<>(home, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> addHome(@RequestBody Homedto homedto) {
        Result result = homeService.createHome(homedto);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> updateHome(@PathVariable Long id, @RequestBody Homedto homedto) {
        Result result = homeService.updateHome(homedto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> deleteHome(@PathVariable Long id) {
        Result result = homeService.deleteHome(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
