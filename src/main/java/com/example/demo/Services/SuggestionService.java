package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Activity;
import com.example.demo.Repo.ActivityRepository;

@Service
public class SuggestionService {

    @Autowired
    private ActivityRepository activityRepo;

    // GENERATE SUGGESTION
    public String generateSuggestion(int userId) {

        List<Activity> list = activityRepo.findByUserUserId(userId);

        int productive = 0;
        int distracting = 0;

        for (Activity a : list) {
            if (a.getCategory().equalsIgnoreCase("PRODUCTIVE")) {
                productive++;
            } else {
                distracting++;
            }
        }

        if (list.isEmpty()) {
            return "No activity recorded 👍";
        }

        if (distracting > productive) {
            return "Reduce distracting apps 🚫";
        } else {
            return "Great job staying productive 👍";
        }
    }
}