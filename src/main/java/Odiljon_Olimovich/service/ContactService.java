package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Contactdto;
import Odiljon_Olimovich.model.About;
import Odiljon_Olimovich.model.Contact;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.AboutRepo;
import Odiljon_Olimovich.repository.ContactRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {


    @Autowired
    ContactRepo contactRepo;

    @Autowired
    AboutRepo aboutRepo;


    // get all
    public List<Contact> getContacts() {
        return contactRepo.findAll();
    }

    // get by id
    public Contact getContactById(Long id) {
        return contactRepo.findById(id).get();
    }

    // create
    public Result createContact(Contactdto contactdto) {
        boolean exists = contactRepo.existsByname(contactdto.getName());
        if (exists) {
            return new Result(false, "Contact with this name already exists");
        }
        Contact contact = new Contact();
        contact.setName(contactdto.getName());
        contact.setSurname(contactdto.getSurname());
        contact.setEmail(contactdto.getEmail());
        contact.setPassword(contactdto.getPassword());

        Optional<About> aboutOptional = aboutRepo.findById(contactdto.getAbouts());
        About about = aboutOptional.get();
        contact.setAbouts((List<About>) about);
        contactRepo.save(contact);
        return new Result(true, "Contact created");
    }

    // update
    public Result updateContact(Contactdto contactdto, Long id) {
        Optional<Contact> contactOptional = contactRepo.findById(id);
        if (contactOptional.isPresent()) {
            Contact contact = contactOptional.get();
            contact.setName(contactdto.getName());
            contact.setSurname(contactdto.getSurname());
            contact.setEmail(contactdto.getEmail());
            contact.setPassword(contactdto.getPassword());

            Optional<About> aboutOptional = aboutRepo.findById(contactdto.getAbouts());
            About about = aboutOptional.get();
            contact.setAbouts((List<About>) about);
            contactRepo.save(contact);
            return new Result(true, "Contact updated");
        }
        return new Result(false, "Contact not found");
    }

    // delete
    public Result deleteContact(Long id) {
        contactRepo.deleteById(id);
        return new Result(true, "Contact deleted");
    }
}
