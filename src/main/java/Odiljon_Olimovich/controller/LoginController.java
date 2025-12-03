package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Logindto;
import Odiljon_Olimovich.model.Login;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/login")
public class LoginController {



    @Autowired
    LoginService loginService;


    @GetMapping
    public HttpEntity<?> login() {
        List<Login> logins = loginService.findAll();
        return new ResponseEntity<>(logins, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> login(@PathVariable Long id) {
        Login login = loginService.findbyid(id);
        return new ResponseEntity<>(login, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> login(@RequestBody Logindto logindto) {
        Result result = loginService.createLogin(logindto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> login(@PathVariable Long id, @RequestBody Logindto logindto) {
        Result result = loginService.updateLogin(logindto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> logout(@PathVariable Long id) {
        Result result = loginService.deletelogindto(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
