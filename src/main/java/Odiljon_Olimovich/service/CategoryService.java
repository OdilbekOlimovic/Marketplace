package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Categorydto;
import Odiljon_Olimovich.model.Category;
import Odiljon_Olimovich.model.Home;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.CategoryRepo;
import Odiljon_Olimovich.repository.HomeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {


    @Autowired
    CategoryRepo categoryRepo;

    @Autowired
    HomeRepo homeRepo;


    // get all
    public List<Category> findAll() {
        return categoryRepo.findAll();
    }

    // get by id
    public Category findById(Long id) {
        return categoryRepo.findById(id).get();
    }


    // create
    public Result save(Categorydto categorydto) {
        boolean exists = categoryRepo.existsByName(categorydto.getName());
        if (exists) {
            return new Result(false, "Category with this name already exists");
        }
        Category category = new Category();
        category.setName(categorydto.getName());

        Optional<Home> homeOptional = homeRepo.findById(categorydto.getHomes());
        Home home = homeOptional.get();
        category.setHomes((List<Home>) home);
        categoryRepo.save(category);
        return new Result(true, "Category saved");
    }

    // update
    public Result update(Categorydto categorydto, Long id) {
        Optional<Category> categoryOptional = categoryRepo.findById(id);
        if (categoryOptional.isPresent()) {
            Category category = categoryOptional.get();
            category.setName(categorydto.getName());

            Optional<Home> homeOptional = homeRepo.findById(categorydto.getHomes());
            Home home = homeOptional.get();
            category.setHomes((List<Home>) home);
            categoryRepo.save(category);
            return new Result(true, "Category updated");
        }
        return new Result(false, "Category not found");
    }

    // delete
    public Result delete(Long id) {
        categoryRepo.deleteById(id);
        return new Result(true, "Category deleted");
    }
}
