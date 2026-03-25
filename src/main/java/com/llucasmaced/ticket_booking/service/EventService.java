package com.llucasmaced.ticket_booking.service;

import com.llucasmaced.ticket_booking.model.Event;
import com.llucasmaced.ticket_booking.repository.EventRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event registerEvent(String name, LocalDateTime dateEvent, Long totalTickets){
    Event event = new Event(UUID.randomUUID().toString(), name, dateEvent, totalTickets, totalTickets);
    eventRepository.save(event);
    return event;
    }

    public Optional<Event> findById(String id){
        Optional<Event> event = eventRepository.findById(id);
        if (event.isEmpty()){
            new BadRequestException("Event doesn't exists");
        }
       return event;
    }

    public List<Event> findAll(){
        return eventRepository.findAll();
    }

    public void decreaseQuatitity(String id) throws BadRequestException {
        Event event = findById(id)
                .orElseThrow(() -> new BadRequestException("Event doesn't exists"));
        event.setAvailableTickets(event.getAvailableTickets() - 1);
        eventRepository.save(event);
    }

}
