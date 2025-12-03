package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Aboutdto;
import Odiljon_Olimovich.model.About;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.AboutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/about")
public class AboutController {


    @Autowired
    AboutService aboutService;


    @GetMapping
    public HttpEntity<?> about() {
        List<About> aboutList = aboutService.getAbout();
        return new ResponseEntity<>(aboutList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> about(@PathVariable Long id) {
        About about = aboutService.getAboutById(id);
        return new ResponseEntity<>(about, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> about(@RequestBody Aboutdto aboutdto) {
        Result result = aboutService.addAbout(aboutdto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> about(@PathVariable Long id, @RequestBody Aboutdto aboutdto) {
        Result result = aboutService.updateabout(aboutdto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> deleteabout(@PathVariable Long id) {
        Result result = aboutService.deleteabout(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
