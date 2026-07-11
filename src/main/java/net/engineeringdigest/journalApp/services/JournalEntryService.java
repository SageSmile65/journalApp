package net.engineeringdigest.journalApp.services;

import lombok.RequiredArgsConstructor;
import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.repos.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(JournalEntry journalEntry) {
        journalEntryRepository.save(journalEntry);
    }

    public JournalEntry getJournalEntryById(ObjectId journalEntryId) {
        return journalEntryRepository.findById(journalEntryId).orElse(null);
    }

    public ArrayList<JournalEntry> getAllJournalEntries() {
        return new ArrayList<>(journalEntryRepository.findAll());
    }

    public void deleteEntryById(ObjectId journalEntryId) {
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
