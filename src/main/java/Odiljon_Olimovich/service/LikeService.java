package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Likedto;
import Odiljon_Olimovich.model.Like;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.LikeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LikeService {

    @Autowired
    LikeRepo likeRepo;

    // get all
    public List<Like> findAll() {
        return likeRepo.findAll();
    }

    // get by id
    public Like findOne(Long id) {
        return likeRepo.findById(id).get();
    }

    // create
    public Result save(Likedto likedto) {
        Like like = new Like();
        like.setCount(likedto.getCount());
        likeRepo.save(like);
        return new Result(true, "Like saved successfully");
    }

    // update
    public Result update(Likedto likedto, Long id) {
        Optional<Like> like = likeRepo.findById(id);
        if (like.isPresent()) {
            Like like1 = like.get();
            like1.setCount(likedto.getCount());
            likeRepo.save(like1);
            return new Result(true, "Like updated successfully");
        }
        return new Result(false, "Like not found");
    }

    // delete
    public Result delete(Long id) {
        likeRepo.deleteById(id);
        return new Result(true, "Like deleted successfully");
    }
}
