package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Aboutdto;
import Odiljon_Olimovich.model.About;
import Odiljon_Olimovich.model.Photo;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.AboutRepo;
import Odiljon_Olimovich.repository.PhotoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AboutService {


    @Autowired
    AboutRepo aboutRepo;

    @Autowired
    PhotoRepo photoRepo;

    // get all
    public List<About> getAbout() {
        return aboutRepo.findAll();
    }

    // get by id
    public About getAboutById(Long id) {
        return aboutRepo.findById(id).get();
    }


    // create
    public Result addAbout(Aboutdto aboutdto) {
        boolean exists = aboutRepo.existsByName(aboutdto.getName());
        if (exists) {
            return new Result(false, "Already exists about with name: ");
        }
        About about = new About();
        about.setName(aboutdto.getName());
        about.setDescription(aboutdto.getDescription());

        Optional<Photo> photoOptional = photoRepo.findById(aboutdto.getPhotos());
        Photo photo = photoOptional.get();
        about.setPhotos((List<Photo>) photo);
        aboutRepo.save(about);
        return new Result(true, "Added about with name: ");
    }

    // update
    public Result updateabout(Aboutdto aboutdto, Long id) {
        Optional<About> aboutOptional = aboutRepo.findById(id);
        if (aboutOptional.isPresent()) {
            About about = aboutOptional.get();
            about.setName(aboutdto.getName());
            about.setDescription(aboutdto.getDescription());

            Optional<Photo> photoOptional = photoRepo.findById(aboutdto.getPhotos());
            Photo photo = photoOptional.get();
            about.setPhotos((List<Photo>) photo);
            aboutRepo.save(about);
            return new Result(true, "Updated about with name: ");
        }
        return new Result(false, "No about with name: ");
    }

    // delete
    public Result deleteabout(Long id) {
        aboutRepo.deleteById(id);
        return new Result(true, "Deleted about with name: ");
    }
}
