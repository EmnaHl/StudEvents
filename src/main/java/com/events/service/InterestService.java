package com.events.service;

import com.events.entity.Event;
import com.events.entity.Interest;
import com.events.entity.User;
import com.events.repository.InterestRepository;
import com.events.repository.eventRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterestService {

    @Autowired
    private InterestRepository repo;

    @Autowired
    private eventRepository eventRepository;

    public void addInterest(Long userId, Long eventId) {

        User user = new User();
        user.setId(userId);

        Event event = new Event();
        event.setId(eventId);

        Interest i = new Interest();
        i.setUser(user);
        i.setEvent(event);

        repo.save(i);
    }

    public List<Event> getUserInterests(Long userId) {
        return repo.findEventsByUserId(userId);
    }
    @Transactional
    public void removeInterest(Long userId, Long eventId) {
        repo.deleteByUserIdAndEventId(userId, eventId);
    }
}
