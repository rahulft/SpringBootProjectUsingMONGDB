package com.rahulft.engineeringDigest.controller;

import com.rahulft.engineeringDigest.entity.Users;
import com.rahulft.engineeringDigest.repository.UserRepository;
import com.rahulft.engineeringDigest.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/users")
public class UserEntryController {

    @Autowired
    private UserService userService;

    @GetMapping("/all")
    public ResponseEntity<List<Users>> getAllUsers() {
        List<Users> users = userService.getAllUsers();

        if (users != null && !users.isEmpty())
            return new ResponseEntity<>(users, HttpStatus.OK);


        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/post")
    public ResponseEntity<String> createAUser(@RequestBody Users user) {
        try {


            userService.saveUser(user);
            return new ResponseEntity<>("user got created ", HttpStatus.CREATED);


        } catch (Exception e) {
            return new ResponseEntity<>(" user is not created ", HttpStatus.NOT_FOUND);

        }
    }

    @PutMapping("/update/{username}")
    public ResponseEntity<Users> updateTheUser(@RequestBody Users user,@PathVariable String username) {
        Users userInDb = userService.findByUserName(username);
        if (userInDb != null) {
            userInDb.setUserName(user.getUserName());
            userInDb.setPassword(user.getPassword());
            userService.saveUser(userInDb);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);


    }
    @DeleteMapping
    public ResponseEntity<String> deleteTheUser(@PathVariable ObjectId userId ){
        userService.deleteById(userId);
        return new ResponseEntity<>("User Deleted SucessFully " , HttpStatus.NOT_FOUND);

    }
}
