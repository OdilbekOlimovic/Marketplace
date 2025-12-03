package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Addressdto;
import Odiljon_Olimovich.model.Address;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.AddressRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AddressService {

    @Autowired
    AddressRepo addressRepo;

    // get all
    public List<Address> getall(){
        return addressRepo.findAll();
    }

    // get by id
    public Address getbyid(Long id){
        return addressRepo.findById(id).get();
    }

    // create
    public Result save(Addressdto addressdto){
        Address address = new Address();
        address.setCity(addressdto.getCity());
        address.setCountry(addressdto.getCountry());
        address.setRegion(addressdto.getRegion());
        address.setPhone_number(addressdto.getPhone_number());
        addressRepo.save(address);
        return new Result(true, "Address saved");
    }

    // update
    public Result update(Addressdto addressdto, Long id){
        Optional<Address> address = addressRepo.findById(id);
        if(address.isPresent()){
            Address address1 = address.get();
            address1.setCity(addressdto.getCity());
            address1.setCountry(addressdto.getCountry());
            address1.setRegion(addressdto.getRegion());
            address1.setPhone_number(addressdto.getPhone_number());
            addressRepo.save(address1);
            return new Result(true, "Address updated");
        }
        return new Result(false, "Address not found");
    }

    // delete
    public Result delete(Long id){
        addressRepo.deleteById(id);
        return new Result(true, "Address deleted");
    }
}
