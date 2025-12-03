package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Cardsdto;
import Odiljon_Olimovich.model.Cards;
import Odiljon_Olimovich.model.Photo;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.CardsRepo;
import Odiljon_Olimovich.repository.PhotoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.smartcardio.Card;
import java.util.List;
import java.util.Optional;

@Service
public class CardsService {



    @Autowired
    CardsRepo cardsRepo;

    @Autowired
    PhotoRepo photoRepo;


    // get all
    public List<Cards> getCards() {
        return cardsRepo.findAll();
    }

    // get by id
    public Cards getCard(Long id) {
        return cardsRepo.findById(id).get();
    }


    // create
    public Result createCard(Cardsdto cardsdto) {
        boolean exists = cardsRepo.existsByName(cardsdto.getName());
        if (exists) {
            return new Result(false, "Card already exists");
        }

        Cards cards = new Cards();
        cards.setName(cardsdto.getName());
        cards.setDescription(cardsdto.getDescription());
        cards.setLike_kount(cardsdto.getLike_kount());

        Optional<Photo> photoOptional = photoRepo.findById(cardsdto.getPhotos());
        Photo photo = photoOptional.get();
        cards.setPhotos((List<Photo>) photo);
        cardsRepo.save(cards);
        return new Result(true, "Card created");
    }


    // update
    public Result updateCard(Cardsdto cardsdto, Long id) {
        Optional<Cards> cardsOptional = cardsRepo.findById(id);
        if (!cardsOptional.isPresent()) {
            Cards cards = new Cards();
            cards.setName(cardsdto.getName());
            cards.setDescription(cardsdto.getDescription());
            cards.setLike_kount(cardsdto.getLike_kount());

            Optional<Photo> photoOptional = photoRepo.findById(cardsdto.getPhotos());
            Photo photo = photoOptional.get();
            cards.setPhotos((List<Photo>) photo);
            cardsRepo.save(cards);
            return new Result(true, "Card updated");
        }
        return new Result(false, "Card already exists");
    }


    // delete
    public Result cardDelete(Long id) {
        cardsRepo.deleteById(id);
        return new Result(true, "Card deleted");
    }
}
