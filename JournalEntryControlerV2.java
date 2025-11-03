package com.rahulft.engineeringDigest.controller;

import com.rahulft.engineeringDigest.entity.JournalEntry;
import com.rahulft.engineeringDigest.entity.Users;
import com.rahulft.engineeringDigest.service.JournalEntryServiceImplements;
import com.rahulft.engineeringDigest.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/journal")
public class JournalEntryControlerV2 {


    @Autowired
    private JournalEntryServiceImplements journalEntryServiceImplements;

    @Autowired
    private UserService userService;






    @GetMapping("/all/{userName}")
    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser (@PathVariable String userName){
        Users findingUserName  = userService.findByUserName(userName);

      List<JournalEntry> journalEntries = findingUserName.getJournalEntries();
      if(journalEntries != null && !journalEntries.isEmpty()){
          return new ResponseEntity<>( journalEntries , HttpStatus.OK);

      }
      else {
          return new ResponseEntity<>(HttpStatus.NOT_FOUND);

      }



    }
    // psoting the user

    @PostMapping("{userName}")
@ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> createAJob(@RequestBody JournalEntry journalEntry ,@PathVariable String userName){
        try{

            journalEntry.setDate(LocalDateTime.now());

            journalEntryServiceImplements.saveJournalEntry(journalEntry,userName);
            return new ResponseEntity<>("journal Entry created SuccessFully", HttpStatus.CREATED);

        } catch (RuntimeException e) {
            return new ResponseEntity<>(" the JOurnal entry is not created " ,  HttpStatus.BAD_REQUEST);

        }



    }

    // find by id
    @GetMapping("/id/{id}")
    public ResponseEntity<JournalEntry> findById(@PathVariable ObjectId id ){
        Optional<JournalEntry> journalEntry = journalEntryServiceImplements.SerachById(id);

        if(journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK
            );

        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);





    }
    // delete the id
    @DeleteMapping("/id/{userName}/{id}")
     public ResponseEntity <String>  deleteJournalEntryById(@PathVariable ObjectId id, @PathVariable String userName){

        journalEntryServiceImplements.deleteById(id,userName);
        return new ResponseEntity<>("JournalEntry Deleted Successfully ", HttpStatus.OK);

    }

    @PutMapping("/id/{userName}/{id}")
    public ResponseEntity <JournalEntry> updateJournalEntry(@PathVariable ObjectId id ,
                                                            @RequestBody  JournalEntry newEntry ,
                                                            @PathVariable String userName ){
         JournalEntry old = journalEntryServiceImplements.SerachById(id).orElse(null);

         if( old != null ){
                old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
                old.setContent(newEntry.getContent() !=null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
         }

         journalEntryServiceImplements.saveJournalEntry(old);
         return new ResponseEntity<>( old , HttpStatus.OK);







    }


}
