package com.harish.journal.service;

import com.harish.journal.entity.JournalEntry;
import com.harish.journal.entity.User;
import com.harish.journal.repository.JournalEntryRepo;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
//@Slf4j
public class JournalEntryService {

    @Autowired
    private JournalEntryRepo journalEntryRepo;

    @Autowired
    private UserService userService;

    private static final Logger logger =
            LoggerFactory.getLogger(JournalEntryService.class);

    // CREATE
    public void saveEntry(JournalEntry journalEntry, String userName) {

        User user = userService.findByUserName(userName);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        journalEntry.setDate(LocalDateTime.now());
        JournalEntry saved = journalEntryRepo.save(journalEntry);

        user.getJournalEntries().add(saved);
        userService.saveUser(user);
    }

    // READ ALL
    public List<JournalEntry> getAll() {
        return journalEntryRepo.findAll();
    }

    // READ BY ID
    public Optional<JournalEntry> findById(ObjectId id) {
        return journalEntryRepo.findById(id);
    }

    // DELETE BY ID
    public void deleteById(ObjectId id) {
        journalEntryRepo.deleteById(id);
    }

    // UPDATE
    public JournalEntry updateById(ObjectId id, JournalEntry newEntry) {

        JournalEntry old = journalEntryRepo.findById(id).orElse(null);

        if (old == null) return null;

        if (newEntry.getTitle() != null && !newEntry.getTitle().isEmpty()) {
            old.setTitle(newEntry.getTitle());
        }

        if (newEntry.getContent() != null && !newEntry.getContent().isEmpty()) {
            old.setContent(newEntry.getContent());
        }

        old.setDate(LocalDateTime.now());

        return journalEntryRepo.save(old);
    }
}
