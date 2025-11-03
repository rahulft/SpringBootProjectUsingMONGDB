//package com.rahulft.engineeringDigest.controller;
//
//import com.rahulft.engineeringDigest.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/journal")
//public class JournalEntryControler {
//
//
//    private Map<Long , JournalEntry> journalEntries =  new HashMap<>();
//
//
//    @GetMapping("/all")
//    public List<JournalEntry> getAll (){
//        return new ArrayList<>(journalEntries.values());
//
//    }
//    @PostMapping("/post")
//
//    public String createAJob(@RequestBody JournalEntry journalEntry){
//        journalEntries.put(journalEntry.getId(), journalEntry);
//        return "Job is Successfully Created ";
//
//
//    }
//    @GetMapping("/id/{id}")
//    public JournalEntry findById(@PathVariable Long id ){
//       return journalEntries.get(id);
//
//
//
//    }
//
//
//}
