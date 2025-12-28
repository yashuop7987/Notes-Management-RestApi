package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Note;
import com.example.demo.repository.NoteRepsitory;

@Service
public class NoteService {

	@Autowired
	private NoteRepsitory noteRepo; 
	
	public String addNote(Note note)
	{
	  noteRepo.save(note);
	  return "added";
	}
	
	public List<Note> getAll(){
		return noteRepo.findAll();
	}
}
