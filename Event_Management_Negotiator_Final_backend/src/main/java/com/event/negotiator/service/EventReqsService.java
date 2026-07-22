package com.event.negotiator.service;

import com.event.negotiator.model.EventReqs;
import com.event.negotiator.repository.EventReqsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventReqsService {

    @Autowired
    private EventReqsRepository eventReqsRepository;

    public List<EventReqs> getAllEvents() {
        return eventReqsRepository.findAll();
    }

    public EventReqs saveEvent(EventReqs event) {
        if (event.getId() == null || event.getId().isEmpty()) {
            event.setId("e" + (eventReqsRepository.count() + 1));
        }
        return eventReqsRepository.save(event);
    }
}
