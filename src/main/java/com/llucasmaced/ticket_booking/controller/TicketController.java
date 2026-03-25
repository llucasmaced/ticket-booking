package com.llucasmaced.ticket_booking.controller;

import com.llucasmaced.ticket_booking.dto.TicketRegisterDTO;
import com.llucasmaced.ticket_booking.model.Ticket;
import com.llucasmaced.ticket_booking.service.TicketService;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    private ResponseEntity<?> registerTicket(@RequestBody TicketRegisterDTO data) throws BadRequestException {
        Ticket ticket = ticketService.registerTicket(data.event());
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").
                buildAndExpand(ticket.getId())
                .toUri();
        return ResponseEntity.created(uri).body(ticket);
    }

    @GetMapping
    private Optional<Ticket> findById(@PathVariable String id){
        return ticketService.findById(id);
    }

    @GetMapping("{id}")
    private List<Ticket> findAll(){
        return ticketService.findAll();
    }


}
