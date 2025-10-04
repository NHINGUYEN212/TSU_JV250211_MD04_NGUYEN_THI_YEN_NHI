package com.ra.final_exam_javaweb.model.dto;

import com.ra.final_exam_javaweb.model.entity.FlightStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class FlightCreateRequest {

    @NotBlank(message = "Ten chuyen bay khong duoc de trong")
    private String flightName;

    @NotBlank(message = "Diem xuat phat khong duoc de trong")
    private String startingPoint;

    @NotBlank(message = "Diem den khong duoc de trong")
    private String destination;

    @NotNull(message = "Ngay khoi hanh khong duoc de trong")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate departureDate;

    @NotNull(message = "Thoi gian bay khong duoc de trong")
    private int travelTime;

    @NotBlank(message = "Don vi thoi gian khong duoc de trong")
    private String timeUnit;

    @NotNull(message = "Vui long chon anh")
    private MultipartFile travelImageFile;

}
