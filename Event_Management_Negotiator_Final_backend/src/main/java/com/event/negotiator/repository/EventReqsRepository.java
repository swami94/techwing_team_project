package com.event.negotiator.repository;

import com.event.negotiator.model.EventReqs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventReqsRepository extends JpaRepository<EventReqs, String> {
}
