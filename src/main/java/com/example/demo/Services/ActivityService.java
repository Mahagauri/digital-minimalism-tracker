package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Activity;
import com.example.demo.Repo.ActivityRepository;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository activityRepo;

    // ADD ACTIVITY
    public Activity addActivity(Activity activity) {
        return activityRepo.save(activity);
    }

    // GET ACTIVITIES
    public List<Activity> getActivities(int userId) {
        return activityRepo.findByUserUserId(userId);
    }
}