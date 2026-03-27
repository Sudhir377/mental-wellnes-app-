package com.project.mentalwellness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.mentalwellness.model.Mood;
import com.project.mentalwellness.repository.MoodRepository;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/moods")
public class MoodController {

    @Autowired
    private MoodRepository moodRepository;

    // ✅ TEST
    @GetMapping("/test")
    public String test() {
        return "Mental Wellness App is Running!";
    }

    // ✅ SAVE MOOD
    @PostMapping
    public Mood saveMood(@RequestBody Mood mood) {
        return moodRepository.save(mood);
    }

    // ✅ GET ALL MOODS
    @GetMapping
    public List<Mood> getAllMoods() {
        return moodRepository.findAll();
    }
    @DeleteMapping("/{id}")
    public void deleteMood(@PathVariable Long id) {
        moodRepository.deleteById(id);
    }
}
