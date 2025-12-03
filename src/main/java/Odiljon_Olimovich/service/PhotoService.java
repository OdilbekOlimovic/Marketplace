package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Photodto;
import Odiljon_Olimovich.model.Photo;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.PhotoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PhotoService {

    @Autowired
    PhotoRepo photoRepo;

    // get all
    public Iterable<Photo> findAll() {
        return photoRepo.findAll();
    }


    // get by id
    public Photo findById(Integer id) {
        return photoRepo.findById(id).get();
    }


    // create
    public Result save(Photodto photodto) {
        Photo photo = new Photo();
        photo.setName(photodto.getName());
        photo.setDescription(photodto.getDescription());
        photoRepo.save(photo);
        return new Result(true,"Photo Saved");
    }


    // update
    public Result update(Photodto photodto, Integer id) {
        Optional<Photo> photo = photoRepo.findById(id);
        if (photo.isPresent()) {
            Photo p = photo.get();
            p.setName(photodto.getName());
            p.setDescription(photodto.getDescription());
            photoRepo.save(p);
            return new Result(true,"Photo Updated");
        }
        return new Result(false,"Photo Not Found");
    }

    // delete
    public Result delete(Integer id) {
        photoRepo.deleteById(id);
        return new Result(true,"Photo Deleted");
    }
}
