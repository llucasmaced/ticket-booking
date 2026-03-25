package com.llucasmaced.ticket_booking.dto;

import com.llucasmaced.ticket_booking.model.Ticket;

public record PurchaseRegisterDTO(String userEmail, String ticketId) {
}
