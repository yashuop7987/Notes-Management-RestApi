package com.example.demo.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.Note;
import com.example.demo.repository.NoteRepsitory;
import com.example.demo.service.NoteService;

@Controller
@RequestMapping("/notes")
public class NoteController {

   
	
	@Autowired
	private NoteService noteService;

    @PostMapping("/create")
	public String createNote(Note note)
	{
		noteService.addNote(note);
		return "notes";
		
	}
	
	@GetMapping("/all")
	public String showNotes(Model model)
	{
		model.addAttribute("note", noteService.getAll());
        return "all";
	}
	@GetMapping("/allList")
	public String allNotes(Model model)
	{
		model.addAttribute("note", noteService.getAll());
        return "editnote";
	}
	
}
