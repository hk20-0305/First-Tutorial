//package com.harish.journal.controller;
//
//import com.harish.journal.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal")
//public class JournalEntryController {
//
//    private final Map<String, JournalEntry> journalEntries = new HashMap<>();
//
//    @GetMapping
//    public List<JournalEntry> getAll() {
//        return new ArrayList<>(journalEntries.values());
//    }
//
//    @PostMapping("/create")
//    public boolean createEntry(@RequestBody JournalEntry myEntry) {
//        journalEntries.put(myEntry.getId(), myEntry);
//        return true;
//    }
//
//    @GetMapping("/id/{myid}")
//    public JournalEntry getJournalEntryId(@PathVariable String myid) {
//        return journalEntries.get(myid);
//    }
//
//    @DeleteMapping("/id/{myid}")
//    public JournalEntry deleteJournalById(@PathVariable String myid) {
//        return journalEntries.remove(myid);
//    }
//
//    @PutMapping("/id/{id}")
//    public JournalEntry updateById(@PathVariable String id, @RequestBody JournalEntry myEntry) {
//        return journalEntries.put(id, myEntry);
//    }
//}
