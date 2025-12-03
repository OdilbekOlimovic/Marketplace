package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Icondto;
import Odiljon_Olimovich.model.Icon;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.IconRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IconService {


    @Autowired
    IconRepo iconRepo;

    // get all
    public List<Icon> findAll() {
        return iconRepo.findAll();
    }

    // get by id
    public Icon findById(Long id) {
        return iconRepo.findById(id).get();
    }

    // create
    public Result save(Icondto icondto) {
        Icon icon = new Icon();
        icon.setName(icondto.getName());
        icon.setSize(icondto.getSize());
        iconRepo.save(icon);
        return new Result(true, "Icon saved");
    }


    // update
    public Result update(Icondto icondto, Long id) {
        Optional<Icon> icon = iconRepo.findById(id);
        if (icon.isPresent()) {
            Icon old = icon.get();
            old.setName(icondto.getName());
            old.setSize(icondto.getSize());
            iconRepo.save(old);
            return new Result(true, "Icon updated");
        }
        return new Result(false, "Icon not found");
    }


    // delete
    public Result delete(Long id) {
        iconRepo.deleteById(id);
        return new Result(true, "Icon deleted");
    }
}
