package com.krishu.notetaking.Repo;

import com.krishu.notetaking.Model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repo extends JpaRepository<Note,Integer> {
}
