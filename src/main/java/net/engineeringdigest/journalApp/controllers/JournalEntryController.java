package net.engineeringdigest.journalApp.controllers;

import lombok.RequiredArgsConstructor;
import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.services.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public ArrayList<JournalEntry> getJournalEntry() {
        return journalEntryService.getAllJournalEntries();
    }

    @PostMapping
    public void writeJournalEntry(@RequestBody JournalEntry journalEntry) {
        journalEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(journalEntry);
    }

    @GetMapping("id/{id}")
    public JournalEntry getJournalEntry(@PathVariable ObjectId id) {
        return journalEntryService.getJournalEntryById(id);
    }

    @DeleteMapping("id/{id}")
    public void deleteJournalEntry(@PathVariable ObjectId id) {
        journalEntryService.deleteEntryById(id);
    }

    @PutMapping("id/{id}")
    public void updateJournalEntry(@PathVariable ObjectId id,@RequestBody JournalEntry journalEntry) {
        journalEntryService.updateJournalEntry(id, journalEntry);
    }
}
