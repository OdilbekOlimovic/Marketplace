package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Cartdto;
import Odiljon_Olimovich.model.Cards;
import Odiljon_Olimovich.model.Cart;
import Odiljon_Olimovich.model.Photo;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.CardsRepo;
import Odiljon_Olimovich.repository.CartRepo;
import Odiljon_Olimovich.repository.PhotoRepo;
import com.fasterxml.jackson.annotation.OptBoolean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.smartcardio.Card;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    CartRepo cartRepo;

    @Autowired
    PhotoRepo photoRepo;

    @Autowired
    CardsRepo cardsRepo;



    // get all
    public List<Cart> getCarts() {
        return cartRepo.findAll();
    }

    // get by id
    public Cart getCartById(Long id) {
        return cartRepo.findById(id).get();
    }

    // create
    public Result createCart(Cartdto cartdto) {
        boolean exists = cartRepo.existsByQuantity(cartdto.getQuantity());
        if (exists) {
            return new Result(false, "Already exists");
        }
        Cart cart = new Cart();
        cart.setQuantity(cartdto.getQuantity());
        cart.setTotal(cartdto.getTotal());

        Optional<Photo> photoOptional = photoRepo.findById(cartdto.getPhotos());
        Photo photo = photoOptional.get();
        cart.setPhotos((List<Photo>) photo);

        Optional<Cards> cardOptional = cardsRepo.findById(cartdto.getCards());
        Cards cards = cardOptional.get();
        cart.setCards((List<Cards>) cards);
        cartRepo.save(cart);
        return new Result(true, "Cart created");
    }


    // update
    public Result updateCart(Cartdto cartdto, Long id) {
        Optional<Cart> cartOptional = cartRepo.findById(id);
        if (cartOptional.isPresent()) {
            Cart cart = cartOptional.get();
            cart.setQuantity(cartdto.getQuantity());
            cart.setTotal(cartdto.getTotal());

            Optional<Photo> photoOptional = photoRepo.findById(cartdto.getPhotos());
            Photo photo = photoOptional.get();
            cart.setPhotos((List<Photo>) photo);

            Optional<Cards> cardsOptional = cardsRepo.findById(cartdto.getCards());
            Cards cards = cardsOptional.get();
            cart.setCards((List<Cards>) cards);
            cartRepo.save(cart);
            return new Result(true, "Cart updated");
        }
        return new Result(false, "Cart not found");
    }

    // delete
    public Result deleteCart(Long id) {
        cartRepo.deleteById(id);
        return new Result(true, "Cart deleted");
    }
}
