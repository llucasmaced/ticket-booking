package com.llucasmaced.ticket_booking.controller;

import com.llucasmaced.ticket_booking.dto.EventRegisterDTO;
import com.llucasmaced.ticket_booking.dto.EventRegisterResponseDTO;
import com.llucasmaced.ticket_booking.model.Event;
import com.llucasmaced.ticket_booking.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    private ResponseEntity<?> registerEvent(@RequestBody EventRegisterDTO data){
        Event event = eventService.registerEvent(data.name(), data.dateEvent(), data.totalTickets());
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(event.getId())
                .toUri();
        return ResponseEntity.created(uri).body(new EventRegisterResponseDTO("Created with sucess", event));
    }

    @GetMapping("/{id}")
    private Optional<Event> findById(@PathVariable String id){
        return eventService.findById(id);
    }

    @GetMapping
    private List<Event> findAll(){
        return eventService.findAll();
    }

}
