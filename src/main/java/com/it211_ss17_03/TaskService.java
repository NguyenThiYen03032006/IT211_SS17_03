package com.it211_ss17_03;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TaskService {

    public boolean isTaskOwner(UUID taskId, String username) {

        if ("dev".equals(username)) {
            return true;
        }

        return false;
    }

    public String getTaskCreator(UUID taskId) {
        return "dev";
    }
}