package com.ra.final_exam_javaweb.service;

import com.ra.final_exam_javaweb.model.dto.FlightCreateRequest;
import com.ra.final_exam_javaweb.model.dto.FlightUpdateRequest;
import com.ra.final_exam_javaweb.model.entity.Flight;
import com.ra.final_exam_javaweb.model.entity.FlightStatus;
import com.ra.final_exam_javaweb.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FlightService {
    @Autowired
    private FlightRepository flightRepository;
    @Autowired
    private UploadService uploadService;

    public List<Flight> findAll(String searchName) {
        return flightRepository.findAll(searchName);
    }

    public Flight findByStartAndEnd(String start, String end) {
        return flightRepository.findByStartAndEnd(start, end);
    }

    public Flight findById(int id) {
        return flightRepository.findById(id);
    }

    @Transactional
    public void save(FlightCreateRequest dto) {
        String imageUrl = uploadService.uploadFile(dto.getTravelImageFile());
        Flight flight = new Flight();
        flight.setFlightName(dto.getFlightName());
        flight.setStartingPoint(dto.getStartingPoint());
        flight.setDestination(dto.getDestination());
        flight.setDepartureDate(dto.getDepartureDate());
        flight.setTravelTime(dto.getTravelTime());
        flight.setTimeUnit(dto.getTimeUnit());
        flight.setTravelImage(imageUrl);
        flightRepository.save(flight);
    }

    @Transactional
    public void update(FlightUpdateRequest dto) {
        Flight existingFlight = flightRepository.findById(dto.getId());
        if (existingFlight != null) {
            existingFlight.setFlightName(dto.getFlightName());
            existingFlight.setStartingPoint(dto.getStartingPoint());
            existingFlight.setDestination(dto.getDestination());
            existingFlight.setDepartureDate(dto.getDepartureDate());
            existingFlight.setTravelTime(dto.getTravelTime());
            existingFlight.setTimeUnit(dto.getTimeUnit());

            if(dto.getTravelImageFile() != null && !dto.getTravelImageFile().isEmpty()) {
                String newImageUrl = uploadService.uploadFile(dto.getTravelImageFile());
                existingFlight.setTravelImage(newImageUrl);
            }
            flightRepository.update(existingFlight);
        }
    }

    @Transactional
    public boolean changeStatus(int id, int status) {
        Flight flight = flightRepository.findById(id);
        if (flight != null && flight.getStatus() != FlightStatus.COMPLETED) {
            flight.setStatus(FlightStatus.values()[status]);
            flightRepository.update(flight);
            return true;
        }
        return false;
    }

    public FlightUpdateRequest toUpdateDTO(Flight flight) {
        FlightUpdateRequest dto = new FlightUpdateRequest();
        dto.setId(flight.getId());
        dto.setFlightName(flight.getFlightName());
        dto.setStartingPoint(flight.getStartingPoint());
        dto.setDestination(flight.getDestination());
        dto.setDepartureDate(flight.getDepartureDate());
        dto.setTravelTime(flight.getTravelTime());
        dto.setTimeUnit(flight.getTimeUnit());
        dto.setCurrentImageUrl(flight.getTravelImage());
        dto.setStatus(flight.getStatus());
        return dto;
    }
}
