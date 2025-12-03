package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.Contactdto;
import Odiljon_Olimovich.model.Contact;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contact")
public class ContactController {


    @Autowired
    ContactService contactService;

    @GetMapping
    public HttpEntity<?> findAll() {
        List<Contact> contactList = contactService.getContacts();
        return new ResponseEntity<>(contactList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public HttpEntity<?> findById(@PathVariable Long id) {
        Contact contact = contactService.getContactById(id);
        return new ResponseEntity<>(contact, HttpStatus.OK);
    }

    @PostMapping
    public HttpEntity<?> save(@RequestBody Contactdto contactdto) {
        Result result = contactService.createContact(contactdto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Long id, @RequestBody Contactdto contactdto) {
        Result result = contactService.updateContact(contactdto, id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id) {
        Result result = contactService.deleteContact(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
