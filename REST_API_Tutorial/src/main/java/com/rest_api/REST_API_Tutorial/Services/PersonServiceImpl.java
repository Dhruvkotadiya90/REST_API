package com.rest_api.REST_API_Tutorial.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rest_api.REST_API_Tutorial.Entity.Person;
import com.rest_api.REST_API_Tutorial.Repository.PersonRepo;

@Service
public class PersonServiceImpl implements IPersonService {
    
    @Autowired
    private PersonRepo personRepo;

    @Override
    public Person addPerson(Person person) {
        return personRepo.save(person);
    }
    
    @Override
    public List<Person> getAllPersons() {
        return personRepo.findAll();
    }

    @Override
    public void deletePerson(Long id) {
        personRepo.deleteById(id);
    }

}
