package com.Project2.Project2.Controller;
import com.Project2.Project2.entity.JournalEntery;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
//import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/journal")
public class JournalEnteryController {
    private Map<Long, JournalEntery> journalEntery= new HashMap<>();
    @GetMapping
    public List<JournalEntery> getall(){
         return new ArrayList<>(journalEntery.values());
    }
    @PostMapping
    public boolean createEntery(@RequestBody JournalEntery journalentery){
         journalEntery.put(journalentery.getid(), journalentery);
         return true;
    }
    
    
}
