package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Addressdto;
import Odiljon_Olimovich.model.Address;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {


    @Autowired
    AddressService addressService;

    @GetMapping
    public HttpEntity<?> findAll(){
        List<Address> addressList = addressService.getall();
        return new ResponseEntity<>(addressList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id){
        Address address = addressService.getbyid(id);
        return new ResponseEntity<>(address, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> save(@RequestBody Addressdto addressdto){
        Result result = addressService.save(addressdto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Long id, @RequestBody Addressdto addressdto){
        Result result = addressService.update(addressdto,id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id){
        Result result = addressService.delete(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
