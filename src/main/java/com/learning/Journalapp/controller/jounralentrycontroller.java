package com.learning.Journalapp.controller;

import com.learning.Journalapp.Entry.Journalentry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class jounralentrycontroller {
    private Map<Long,Journalentry> journalentries= new HashMap<>();
    @GetMapping
    public List<Journalentry> getAll(){
        return  new ArrayList<>(journalentries.values());
    }
    @PostMapping
    public boolean createentry(@RequestBody Journalentry entry){
        journalentries.put(entry.getId(), entry);
        return true;
    }
    @GetMapping("id/{myid}")
    public Journalentry getjournalentrybyid(@PathVariable Long myid){
        return journalentries.get(myid);
    }

    @DeleteMapping("/id/{id}")
    public Journalentry deleteentrybyid(@PathVariable Long id){
        return journalentries.remove(id);
    }

    @PutMapping("/id/{id}")
    public Journalentry update_entry_by_id(@PathVariable Long id,@RequestBody Journalentry entry){
        return  journalentries.put(id,entry);
    }






}
