package com.ra.final_exam_javaweb.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id", length = 10)
    private int id;

    @Column(name = "flight_name", length = 100, nullable = false)
    private String flightName;

    @Column(name = "starting_point", length = 255, nullable = false)
    private String startingPoint;

    @Column(name = "destination", length = 255, nullable = false)
    private String destination;

    @Column(name = "departure_date", nullable = false)
    private LocalDate departureDate;

    @Column(name = "travel_time", nullable = false, length = 10)
    private int travelTime;

    @Column(name = "time_unit", length = 10, nullable = false)
    private String timeUnit;

    @Column(name = "travel_image", length = 255, nullable = false)
    private String travelImage;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "status")
    private FlightStatus status = FlightStatus.IN_PROGRESS;


}
