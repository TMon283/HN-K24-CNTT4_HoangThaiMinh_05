package org.example.hackathon_de05.service;

import lombok.RequiredArgsConstructor;
import org.example.hackathon_de05.model.entity.BusTrip;
import org.example.hackathon_de05.repository.*;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketOrderService {
    private final TicketOrderRepository ticketOrderRepository;
    private final TicketItemRepository ticketItemRepository;
    private final PassengerRepository passengerRepository;
    private final BusTripRepository busTripRepository;
    private final BusRouteRepository busRouteRepository;

    @Tool(description = """
        This tool allows you to search for bus trips by their name.
        You can use this tool to find trips that match a specific keyword in their name.
        """)
    public String searchTripByName(String keyword) {
        BusTrip trip = busTripRepository.findBusTripsByName(keyword);
        return "Searching for trips with name: " + keyword;
    }

    @Tool(description = """
        This tool allows you to search for bus trips by their route name.
        You can use this tool to find trips that belong to a specific bus route.
           \s""")
    public String searchTripByRoute(String routeName) {
        BusTrip trip = (BusTrip) busTripRepository.findBusTripsByBusRoute(busRouteRepository.findBusRouteByName(routeName));
        return "Searching for trips with route: " + routeName;
    }

    @Tool(description = """
        This tool allows you to get travel information for a specific bus trip.
        You can use this tool to retrieve details about a trip, such as its description, price, and available seats.
           \s""")
    public String getTravelInfo(String tripName) {
        BusTrip trip = busTripRepository.findBusTripsByName(tripName);
        if (trip != null) {
            return "Travel Info for " + tripName + ": " +
                    "Description: " + trip.getDescription() + ", " +
                    "Price: " + trip.getPrice() + ", " +
                    "Available Seats: " + trip.getStock();
        } else {
            return "No travel info found for trip: " + tripName;
        }
    }
}
