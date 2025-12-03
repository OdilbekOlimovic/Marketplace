package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Dislikedto;
import Odiljon_Olimovich.model.Dislike;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.DislikeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DislikeService {

    @Autowired
    DislikeRepo dislikeRepo;


    // get all
    public List<Dislike> getDislikes() {
        return dislikeRepo.findAll();
    }

    // get by id
    public Dislike getDislike(Long id) {
        return dislikeRepo.findById(id).get();
    }

    // create
    public Result createDislike(Dislikedto dislikedto) {
        Dislike dislike = new Dislike();
        dislike.setCount(dislikedto.getCount());
        dislikeRepo.save(dislike);
        return new Result(true, "Disliked Successfully");
    }

    // update
    public Result updateDislike(Dislikedto dislikedto, Long id) {
        Optional<Dislike> dislike = dislikeRepo.findById(id);
        if (dislike.isPresent()) {
            Dislike dislikeObj = dislike.get();
            dislikeObj.setCount(dislikedto.getCount());
            dislikeRepo.save(dislikeObj);
            return new Result(true, "Disliked Successfully");
        }
        return new Result(false, "Disliked Not Found");
    }

    // delete
    public Result deleteDislike(Long id) {
        dislikeRepo.deleteById(id);
        return new Result(true, "Disliked Successfully");
    }
}
