package com.rahulft.engineeringDigest.service;

import com.rahulft.engineeringDigest.entity.JournalEntry;
import com.rahulft.engineeringDigest.entity.Users;
import com.rahulft.engineeringDigest.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryServiceImplements {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;


@Transactional
    public void  saveJournalEntry(JournalEntry journal, String userName){
    try{
        Users user = userService.findByUserName(userName);
        journal.setDate(LocalDateTime.now());
        JournalEntry saved = journalEntryRepository.save(journal);
        user.getJournalEntries().add(saved);
        user.setUserName(null);
        userService.saveUser(user);

    } catch (Exception e) {
        System.out.println(e);
        throw new RuntimeException(" An Error occured while saving the entry ",e );
    }




    }



    public void  saveJournalEntry(JournalEntry journal){
       journalEntryRepository.save(journal);



    }

    public List<JournalEntry> getAllJournalENtries(){
       return journalEntryRepository.findAll();

    }
    public Optional< JournalEntry> SerachById(ObjectId id ){
      return  journalEntryRepository.findById(id);


    }
    public void deleteById(ObjectId journalENtryId, String userName){
       Users user =  userService.findByUserName(userName);
       user.getJournalEntries().removeIf(x-> x.getId().equals(journalENtryId));
       userService.saveUser(user);
        journalEntryRepository.deleteById(journalENtryId);

    }








}
