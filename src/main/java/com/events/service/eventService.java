package com.events.service;

import com.events.entity.Event;
import com.events.repository.eventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class eventService {

    @Autowired
    private eventRepository repo;

    public List<Event> getAllEvents() {
        return repo.findAll();
    }

    public List<Event> searchEvents(String keyword) {

        if (keyword == null || keyword.isEmpty()) {
            return repo.findAll();
        }

        return repo.findByTitleContainingIgnoreCase(keyword);
    }
}
