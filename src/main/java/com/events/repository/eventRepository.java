package com.events.repository;
import com.events.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface eventRepository extends JpaRepository<Event, Long> {

    List<Event> findByTitleContainingIgnoreCase(String keyword);}
