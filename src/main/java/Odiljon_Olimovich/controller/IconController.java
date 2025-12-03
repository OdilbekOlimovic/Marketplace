package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Icondto;
import Odiljon_Olimovich.model.Icon;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.IconService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/icon")
public class IconController {


    @Autowired
    IconService iconService;


    @GetMapping
    public HttpEntity<?> findAll() {
        List<Icon> icons = iconService.findAll();
        return new ResponseEntity<>(icons, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id) {
        Icon icon = iconService.findById(id);
        return new ResponseEntity<>(icon, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> save(@RequestBody Icondto icondto) {
        Result result = iconService.save(icondto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Long id, @RequestBody Icondto dto) {
        Result result = iconService.update(dto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id) {
        Result result = iconService.delete(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
