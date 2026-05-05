
package com.example.demo.Repo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Activity;

public interface ActivityRepository extends JpaRepository<Activity, Integer> {  
     List<Activity> findByUserUserId(int userId);

}