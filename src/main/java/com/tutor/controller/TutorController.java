
package com.tutor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tutor.dto.TutorDTO;
import com.tutor.service.TutorService;

@RestController
@CrossOrigin(value = "*")
@RequestMapping(value = "/tutor")
public class TutorController {

    @Autowired
    private TutorService service;

    // Add Tutor
    @PostMapping("/addTutor")
    public TutorDTO addTutor(@ModelAttribute TutorDTO dto) {

        return service.addTutor(dto);
    }

    // Update Tutor
    @PutMapping("/UpdateTutor/{tutor_id}")
    public TutorDTO updateTutor(
        @PathVariable long tutor_id,
        @ModelAttribute TutorDTO dto) {

        return service.updateTutor(tutor_id, dto);
    }

    // Delete Tutor
    @DeleteMapping("/DeleteTutor/{tutor_id}")
    public String deleteTutor(@PathVariable long tutor_id) {

        return service.deleteTutor(tutor_id);
    }

    // Get Tutor by ID
    @GetMapping("/ViewTutor/{tutor_id}")
    public TutorDTO getTutor(@PathVariable long tutor_id) {

        return service.getTutor(tutor_id);
    }

    // Live Search by Name, Phone Number and Course
    @GetMapping("/SearchTutor")
    public List<TutorDTO> searchTutors(@RequestParam String search) {

        return service.searchTutors(search);
    }

    // Get All Tutors
    @GetMapping({"/", "/AllTutor"})
    public List<TutorDTO> getAllTutors() {

        return service.getAllTutors();
    }
}
