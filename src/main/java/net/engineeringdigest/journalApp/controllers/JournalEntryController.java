package net.engineeringdigest.journalApp.controllers;

import lombok.RequiredArgsConstructor;
import lombok.var;
import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.services.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<ArrayList<JournalEntry>> getJournalEntry() {
        ArrayList<JournalEntry> all = journalEntryService.getAllJournalEntries();
        if(all == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        else return new ResponseEntity(all,HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<JournalEntry> writeJournalEntry(@RequestBody JournalEntry journalEntry) {
        journalEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(journalEntry);
        return new ResponseEntity<>(journalEntry, HttpStatus.CREATED);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<JournalEntry> getJournalEntry(@PathVariable ObjectId id) {
        JournalEntry journalEntry =  journalEntryService.getJournalEntryById(id);
        if(journalEntry == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        else return ResponseEntity.ok(journalEntry);
    }

    @DeleteMapping("id/{id}")
    public ResponseEntity<?> deleteJournalEntry(@PathVariable ObjectId id) {
        JournalEntry journalEntry =  journalEntryService.getJournalEntryById(id);
        if(journalEntry == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        journalEntryService.deleteEntryById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("id/{id}")
    public ResponseEntity<?> updateJournalEntry(@PathVariable ObjectId id,@RequestBody JournalEntry journalEntry) {
        try{
            journalEntryService.updateJournalEntry(id, journalEntry);
            return new ResponseEntity<>(journalEntryService.getJournalEntryById(id),HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
