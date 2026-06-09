package com.krishu.notetaking.Controller;

import com.krishu.notetaking.Model.Note;
import com.krishu.notetaking.Service.GrammerIssue;
import com.krishu.notetaking.Service.GrammerService;
import com.krishu.notetaking.Service.MarkDownService;
import com.krishu.notetaking.Service.NotesService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
public class NotesController {
    private final NotesService service;
    private final MarkDownService mark_service;
    private final GrammerService G_service;

    public NotesController(NotesService service,MarkDownService mark_service,GrammerService g_service){
        this.mark_service=mark_service;
        this.service=service;
        this.G_service=g_service;
    }

    @PostMapping("/addNotes")
    public void addNotes(@RequestBody Note note){
        service.SaveNotes(note);
    }

    @GetMapping("/GetNotes")
    public List<Note> getAllNotes(){
        return service.getAllNotes();
    }

    @GetMapping("/Notes/{id}/render")
    public String renderNote(@PathVariable int id){
        Note note=service.getNotesById(id);
        return mark_service.renderMarkDown(note.getMarkDownContent());
    }

    @PostMapping("/Notes/upload")
    public void uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        service.uploadFile(file);
    }

    @PostMapping("/Notes/CheckGrammer")
    public List<GrammerIssue> checkGrammer(@RequestBody String text) throws IOException {
        return G_service.getIssues(text);
    }
}
