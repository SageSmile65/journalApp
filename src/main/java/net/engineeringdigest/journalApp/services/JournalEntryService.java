package net.engineeringdigest.journalApp.services;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.repos.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class JournalEntryService {

    @Autowired
    private UserService userService;
    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Transactional
    public void saveEntry(JournalEntry journalEntry,String username) {
        User user = userService.getUserByName(username);
        journalEntry.setDate(LocalDateTime.now());
        user.getJournalEntries().add(journalEntry);
        journalEntryRepository.save(journalEntry);
        userService.saveUser(user);
    }

    public JournalEntry getJournalEntryById(ObjectId journalEntryId) {
        return journalEntryRepository.findById(journalEntryId).orElse(null);
    }

    public ArrayList<JournalEntry> getAllJournalEntries() {
        return new ArrayList<>(journalEntryRepository.findAll());
    }

    public void deleteEntryById(ObjectId journalEntryId,String username) {
        User user = userService.getUserByName(username);
        user.getJournalEntries().remove(getJournalEntryById(journalEntryId));
        userService.saveUser(user);
        journalEntryRepository.deleteById(journalEntryId);
    }

    public void updateJournalEntry(ObjectId id,JournalEntry newEntry) {
        JournalEntry old = journalEntryRepository.findById(id).orElse(null);
        if(old != null) {
            if(old.getTitle() != null && !old.getTitle().equals("")) {
                old.setTitle(newEntry.getTitle());
            }
            if(old.getContent() != null && !old.getContent().equals("")) {
                old.setContent(newEntry.getContent());
            }
        }
        if(old == null) {
            throw new RuntimeException("JournalEntry with id " + id + " does not exist");
        }
        journalEntryRepository.save(old);
    }
}
