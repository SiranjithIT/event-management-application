package com.rs.inventoryservice.service;

import com.rs.inventoryservice.entity.Event;
import com.rs.inventoryservice.entity.Venue;
import com.rs.inventoryservice.repository.EventRepository;
import com.rs.inventoryservice.repository.VenueRepository;
import com.rs.inventoryservice.response.EventInventoryResponse;
import com.rs.inventoryservice.response.VenueInventoryResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class InventoryService {
    private EventRepository eventRepository;
    private VenueRepository venueRepository;

    @Autowired
    public InventoryService(final EventRepository eventRepository, VenueRepository venueRepository){
        this.eventRepository = eventRepository;
        this.venueRepository = venueRepository;
    }

    private EventInventoryResponse convertEventRes(Event event){
        return new EventInventoryResponse(event.getId(), event.getName(), event.getLeftCapacity(), event.getVenue(), event.getTicketPrice());
    }

    private VenueInventoryResponse convertVenueRes(Venue venue){
        return new VenueInventoryResponse(venue.getId(), venue.getName(), venue.getTotalCapacity());
    }

    public List<EventInventoryResponse> getAllEvents(){
        return eventRepository.findAll()
                .stream()
                .map(this::convertEventRes)
                .collect(Collectors.toList());
    }

    public VenueInventoryResponse getVenueInformation(final Long venueId){
        return venueRepository.findById(venueId)
                .map(this::convertVenueRes)
                .orElse(null);

    }

    public EventInventoryResponse getEventInventory(final Long eventId){
        final Event event = eventRepository.findById(eventId)
                .orElse(null);

        return eventRepository.findById(eventId)
                .map(this::convertEventRes)
                .orElse(null);
    }

    public void updateEventCapacity(final Long eventId, final Long ticketsBooked) {
        final Event event = eventRepository.findById(eventId).orElse(null);
        event.setLeftCapacity(event.getLeftCapacity() - ticketsBooked);
        eventRepository.saveAndFlush(event);
        log.info("Updated event capacity for event id: {} with tickets booked: {}", eventId, ticketsBooked);
    }
}
