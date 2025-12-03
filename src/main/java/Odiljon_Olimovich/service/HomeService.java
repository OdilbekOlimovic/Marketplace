package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Homedto;
import Odiljon_Olimovich.model.*;
import Odiljon_Olimovich.repository.AddressRepo;
import Odiljon_Olimovich.repository.HomeRepo;
import Odiljon_Olimovich.repository.IconRepo;
import Odiljon_Olimovich.repository.PhotoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HomeService {


    @Autowired
    HomeRepo homeRepo;

    @Autowired
    PhotoRepo photoRepo;

    @Autowired
    AddressRepo addressRepo;

    @Autowired
    IconRepo iconRepo;


    // get all
    public List<Home> getHomes() {
        return homeRepo.findAll();
    }

    // get by id
    public Home getHome(Long id) {
        return homeRepo.findById(id).get();
    }

    // create
    public Result createHome(Homedto homedto) {
        boolean exists = homeRepo.existsByName(homedto.getName());
        if (exists) {
            return new Result(false, "Home already exists");
        }
        Home home = new Home();
        home.setName(homedto.getName());
        home.setDescription(homedto.getDescription());

        Optional<Photo> photoOptional = photoRepo.findById(homedto.getPhotos());
        Photo photo = photoOptional.get();
        home.setPhotos((List<Photo>) photo);

        Optional<Address> addressOptional = addressRepo.findById(homedto.getAddresses());
        Address address = addressOptional.get();
        home.setAddresses((List<Address>) address);

        Optional<Icon> iconOptional = iconRepo.findById(homedto.getIcons());
        Icon icon = iconOptional.get();
        home.setIcons((List<Icon>) icon);
        homeRepo.save(home);
        return new Result(true, "Home created");
    }

    // update
    public Result updateHome(Homedto homedto, Long id) {
        Optional<Home> homeOptional = homeRepo.findById(id);
        if (homeOptional.isPresent()) {
            Home home = homeOptional.get();
            home.setName(homedto.getName());
            home.setDescription(homedto.getDescription());

            Optional<Photo> photoOptional = photoRepo.findById(homedto.getPhotos());
            Photo photo = photoOptional.get();
            home.setPhotos((List<Photo>) photo);

            Optional<Address> addressOptional = addressRepo.findById(homedto.getAddresses());
            Address address = addressOptional.get();
            home.setAddresses((List<Address>) address);

            Optional<Icon> iconOptional = iconRepo.findById(homedto.getIcons());
            Icon icon = iconOptional.get();
            home.setIcons((List<Icon>) icon);

            homeRepo.save(home);
            return new Result(true, "Home updated");
        }
        return new Result(false, "Home not found");
    }

    // delete
    public Result deleteHome(Long id) {
        homeRepo.deleteById(id);
        return new Result(true, "Home deleted");
    }
}
