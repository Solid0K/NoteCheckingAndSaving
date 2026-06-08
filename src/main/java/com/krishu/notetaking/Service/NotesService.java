package com.krishu.notetaking.Service;

import com.krishu.notetaking.Model.Note;
import com.krishu.notetaking.Repo.Repo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesService {
    private final Repo repo;

    public NotesService(Repo repo){
        this.repo=repo;
    }

    public void SaveNotes(Note note){
        repo.save(note);
    }

    public List<Note> getAllNotes(){
        return repo.findAll();
    }
}
