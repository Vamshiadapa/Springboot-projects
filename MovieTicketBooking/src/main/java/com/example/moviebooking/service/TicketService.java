package com.example.moviebooking.service;

import com.example.moviebooking.model.Ticket;

import java.util.List;

public interface TicketService {

    Ticket bookTicket(Ticket ticket);

    List<Ticket> getAllTickets();

    Ticket getTicketById(Long ticketId);

    Ticket updateTicket(Long ticketId, Ticket ticketDetails);

    void cancelTicket(Long ticketId);
}