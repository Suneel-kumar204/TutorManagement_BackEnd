package com.tutor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tutor.model.Tutor;

public interface TutorRepository extends JpaRepository<Tutor, Long> {

    // Live Search by Name, Phone Number and Course
    @Query("SELECT t FROM Tutor t WHERE " +
           "LOWER(t.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "OR t.phonenumber LIKE CONCAT('%', :search, '%') " +
           "OR LOWER(t.course) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Tutor> searchTutors(@Param("search") String search);

}