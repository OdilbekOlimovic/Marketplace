package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Cartdto;
import Odiljon_Olimovich.model.Cart;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {


    @Autowired
    CartService cartService;


    @GetMapping
    public HttpEntity<?> findAll() {
        List<Cart> cartList = cartService.getCarts();
        return new ResponseEntity<>(cartList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id) {
        Cart cart = cartService.getCartById(id);
        return new ResponseEntity<>(cart, HttpStatus.OK);
    }

    @PostMapping("/{id}")
    public HttpEntity<?> addCart(@PathVariable Long id, @RequestBody Cartdto cartdto) {
        Result result = cartService.createCart(cartdto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> updateCart(@PathVariable Long id, @RequestBody Cartdto cartdto) {
        Result result = cartService.updateCart(cartdto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> deleteCart(@PathVariable Long id) {
        Result result = cartService.deleteCart(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
