package com.krishu.notetaking.Service;

import com.krishu.notetaking.Model.Note;
import com.krishu.notetaking.Repo.Repo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

    public Note getNotesById(int id){
        return repo.findById(id).orElse(new Note());
    }

    public void uploadFile(MultipartFile file) throws IOException {
        String content=new String(file.getBytes());
        String title=file.getOriginalFilename();
        if (title == null || !title.toLowerCase().endsWith(".md")) {
            throw new RuntimeException("Invalid file type");
        }
        if(file.isEmpty()){
            throw new RuntimeException("File is empty");
        }
        Note note=new Note();
        note.setTitle(title);
        note.setMarkDownContent(content);
        repo.save(note);
    }
}
