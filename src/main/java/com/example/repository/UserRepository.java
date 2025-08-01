package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{
//Save method
}

//is a Spring Data JPA statement used in Java-based backend development, and here's a 
//breakdown of what it means:
//
//🔹 public interface UserRepository
//This declares an interface named UserRepository.
//
//Interfaces in Java define a contract — they don’t contain implementation,
//just method signatures.
//
//Spring will automatically generate the implementation for this interface.
//
//🔹 extends JpaRepository<User, Long>
//This means UserRepository inherits from JpaRepository, which is part of Spring Data JPA.
//
//JpaRepository is a generic interface that provides CRUD (Create, Read, Update, Delete) 
// operations and more, without writing boilerplate code.
//
//Parameters:
//User: The Entity class that this repository manages. It should be annotated with @Entity.
//
//Long: The type of the primary key (ID) in the User entity.