/*package com.example.journalApp.controller;
import java.util.*;
import com.example.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;


@RestController
@RequestMapping("/_journal")
public class JournalEntryController {
    private Map<Long, JournalEntry> journalentries= new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalentries.values());
    }
    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry)
    {
        journalentries.put(myEntry.getId(), myEntry);
        return true;
    }
    @GetMapping("id/{myid}")
    public JournalEntry getJournalEntry(@PathVariable long myid){
        return journalentries.get(myid);
    }
    @DeleteMapping("id/{myid}")
    public JournalEntry deleteJournalEntry(@PathVariable long myid){
        return journalentries.remove(myid);

    }
    @PutMapping("id/{myid}")
    public JournalEntry updateJournalEntry(@PathVariable long myid, @RequestBody JournalEntry myentry)
    {
        return journalentries.put(myid,myentry);
    }
}*/
