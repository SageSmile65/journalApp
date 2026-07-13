package net.engineeringdigest.journalApp.controllers;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.var;
import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.services.JournalEntryService;
import net.engineeringdigest.journalApp.services.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;
    @Autowired
    private UserService userService;


    @GetMapping("/{username}")
    public ResponseEntity<ArrayList<JournalEntry>> getJournalEntry(@PathVariable String username) {
        User user = userService.getUserByName(username);
        List<JournalEntry> all = user.getJournalEntries();
        if(all == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        else return new ResponseEntity(all,HttpStatus.OK);
    }

    @PostMapping("/{username}")
    public ResponseEntity<?> writeJournalEntry(@RequestBody JournalEntry journalEntry,
                                                          @PathVariable String username) {
        try {
            journalEntryService.saveEntry(journalEntry,username);
            return new ResponseEntity<>(journalEntry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{id}")
    public ResponseEntity<JournalEntry> getJournalEntry(@PathVariable ObjectId id) {
        JournalEntry journalEntry =  journalEntryService.getJournalEntryById(id);
        if(journalEntry == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        else return ResponseEntity.ok(journalEntry);
    }

    @DeleteMapping("id/{username}/{id}")
    public ResponseEntity<?> deleteJournalEntry(@PathVariable ObjectId id,@PathVariable String username) {
        try {
            journalEntryService.deleteEntryById(id,username);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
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
