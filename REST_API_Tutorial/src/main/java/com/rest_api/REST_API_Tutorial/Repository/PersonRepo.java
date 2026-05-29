package com.rest_api.REST_API_Tutorial.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rest_api.REST_API_Tutorial.Entity.Person;

public interface PersonRepo  extends JpaRepository<Person, Long> {

}