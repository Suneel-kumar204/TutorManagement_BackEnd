package com.tutor.service;

import java.util.List;

import com.tutor.dto.TutorDTO;

public interface TutorService {

    TutorDTO addTutor(TutorDTO dto);

    TutorDTO updateTutor(long tutor_id, TutorDTO dto);

    String deleteTutor(long tutor_id);

    TutorDTO getTutor(long tutor_id);

    // Live Search by Name, Phone Number and Course
    List<TutorDTO> searchTutors(String search);

    List<TutorDTO> getAllTutors();

}