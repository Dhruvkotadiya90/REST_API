package com.rest_api.REST_API_Tutorial.Services;


import java.util.List;
import com.rest_api.REST_API_Tutorial.Entity.Person;


public interface IPersonService {

    Person addPerson(Person person);

    List<Person> getAllPersons();

    void deletePerson(Long id);

}
