package com.rahulft.engineeringDigest.service;

import com.rahulft.engineeringDigest.entity.JournalEntry;
import com.rahulft.engineeringDigest.entity.Users;
import com.rahulft.engineeringDigest.repository.JournalEntryRepository;
import com.rahulft.engineeringDigest.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public void  saveUser(Users users){
        userRepository.save(users);


    }

    public List<Users> getAllUsers(){
       return userRepository.findAll();

    }
    public Optional< Users> searchById(ObjectId id ){
      return  userRepository.findById(id);


    }
    public void deleteById(ObjectId userId){
        userRepository.deleteById(userId);

    }
    public Users findByUserName(String username){
        return userRepository.findByUserName(username);


    }








}
