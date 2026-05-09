package com.events.repository;

import com.events.entity.Interest;
import com.events.entity.Event;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InterestRepository extends JpaRepository<Interest, Long> {

    @Query("SELECT i.event FROM Interest i WHERE i.user.id = :userId")
    List<Event> findEventsByUserId(Long userId);
    @Modifying
    @Transactional
    void deleteByUserIdAndEventId(Long userId, Long eventId);
}
