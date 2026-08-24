package com.example.moviebooking.service;

import com.example.moviebooking.exception.TicketNotFoundException;
import com.example.moviebooking.model.Ticket;
import com.example.moviebooking.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    @Autowired
    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Ticket bookTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Ticket getTicketById(Long ticketId) {
        return ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException(ticketId));
    }

    @Override
    public Ticket updateTicket(Long ticketId, Ticket ticketDetails) {
        Ticket existingTicket = getTicketById(ticketId);

        existingTicket.setMovieName(ticketDetails.getMovieName());
        existingTicket.setCustomerName(ticketDetails.getCustomerName());
        existingTicket.setSeatNumber(ticketDetails.getSeatNumber());
        existingTicket.setTicketPrice(ticketDetails.getTicketPrice());

        return ticketRepository.save(existingTicket);
    }

    @Override
    public void cancelTicket(Long ticketId) {
        Ticket existingTicket = getTicketById(ticketId);
        ticketRepository.delete(existingTicket);
    }
}