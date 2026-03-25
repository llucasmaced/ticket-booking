package com.llucasmaced.ticket_booking.dto;

import java.time.LocalDateTime;

public record EventRegisterDTO(String name, LocalDateTime dateEvent,Long totalTickets) {
}
