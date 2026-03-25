package com.llucasmaced.ticket_booking.dto;

import com.llucasmaced.ticket_booking.model.Event;

public record EventRegisterResponseDTO(String message, Event event) {
}
