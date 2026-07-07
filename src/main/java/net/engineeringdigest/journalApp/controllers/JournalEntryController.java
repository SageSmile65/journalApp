package net.engineeringdigest.journalApp.controllers;

import net.engineeringdigest.journalApp.Entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public ArrayList<JournalEntry> getJournalEntry() {
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping
    public void writeJournalEntry(@RequestBody JournalEntry journalEntry) {
        long id =  journalEntry.getId();
        journalEntries.put(id, journalEntry);
    }

    @GetMapping("/{id}")
    public JournalEntry getJournalEntry(@PathVariable long id) {
        return journalEntries.get(id);
    }

    @DeleteMapping("/{id}")
    public void deleteJournalEntry(@PathVariable long id) {
        journalEntries.remove(id);
    }

    @PutMapping("/{id}")
    public void updateJournalEntry(@PathVariable long id,@RequestBody JournalEntry journalEntry) {
        journalEntries.put(id, journalEntry);
    }
}
