package com.event.negotiator.controller;

import com.event.negotiator.model.EventReqs;
import com.event.negotiator.service.EventReqsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventReqsService eventReqsService;

    @GetMapping
    public List<EventReqs> getAllEvents() {
        return eventReqsService.getAllEvents();
    }

    @PostMapping
    public EventReqs saveEvent(@RequestBody EventReqs event) {
        return eventReqsService.saveEvent(event);
    }
}
