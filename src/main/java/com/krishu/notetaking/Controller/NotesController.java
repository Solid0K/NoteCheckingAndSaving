package com.krishu.notetaking.Controller;

import com.krishu.notetaking.Model.Note;
import com.krishu.notetaking.Service.NotesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class NotesController {
    private final NotesService service;

    public NotesController(NotesService service){
        this.service=service;
    }

    @PostMapping("/addNotes")
    public void addNotes(@RequestBody Note note){
        service.SaveNotes(note);
    }

    @GetMapping("/GetNotes")
    public List<Note> getAllNotes(){
        return service.getAllNotes();
    }
}
