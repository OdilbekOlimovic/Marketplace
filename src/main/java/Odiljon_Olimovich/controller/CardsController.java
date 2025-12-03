package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Cardsdto;
import Odiljon_Olimovich.model.Cards;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.CardsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardsController {



    @Autowired
    CardsService cardsService;


    @GetMapping
    public HttpEntity<?> findAll() {
        List<Cards> cardsList = cardsService.getCards();
        return new ResponseEntity<>(cardsList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id) {
        Cards cards = cardsService.getCard(id);
        return new ResponseEntity<>(cards, HttpStatus.OK);
    }


    @PostMapping
    public HttpEntity<?> save(@RequestBody Cardsdto cardsdto) {
        Result result = cardsService.createCard(cardsdto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Long id, @RequestBody Cardsdto cardsdto) {
        Result result = cardsService.updateCard(cardsdto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id) {
        Result result = cardsService.cardDelete(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
