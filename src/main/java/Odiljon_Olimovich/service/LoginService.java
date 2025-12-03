package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Logindto;
import Odiljon_Olimovich.model.Login;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.LoginRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoginService {


    @Autowired
    LoginRepo loginRepo;


    // get all
    public List<Login> findAll() {
        return loginRepo.findAll();
    }

    // get by id
    public Login findbyid(Long id) {
        return loginRepo.findById(id).get();
    }

    // create
    public Result createLogin(Logindto logindto) {
        Login login = new Login();
        login.setEmail(logindto.getEmail());
        login.setPassword(logindto.getPassword());
        loginRepo.save(login);
        return new Result(true,"Login created");
    }

    // update
    public Result updateLogin(Logindto logindto, Long id) {
        Optional<Login> login = loginRepo.findById(id);
        if (login.isPresent()) {
            Login login1 = login.get();
            login1.setEmail(logindto.getEmail());
            login1.setPassword(logindto.getPassword());
            loginRepo.save(login1);
            return new Result(true,"Login updated");
        }
        return new Result(false,"Login not found");
    }


    // delete
    public Result deletelogindto(Long id) {
        loginRepo.deleteById(id);
        return new Result(true,"Login deleted");
    }
}
