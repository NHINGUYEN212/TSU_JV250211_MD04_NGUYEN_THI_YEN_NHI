package com.ra.final_exam_javaweb.controller;

import com.ra.final_exam_javaweb.model.dto.FlightCreateRequest;
import com.ra.final_exam_javaweb.model.dto.FlightUpdateRequest;
import com.ra.final_exam_javaweb.model.entity.Flight;
import com.ra.final_exam_javaweb.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/")
public class FlightController {
    @Autowired
    private FlightService flightService;

    @GetMapping
    public String home() {
        return "index";
    }

    @GetMapping("/flights")
    public String list(@RequestParam(required = false) String searchName,
                       @RequestParam(required = false) String searchStart,
                       @RequestParam(required = false) String searchEnd,
                       Model model) {
        List<Flight> flights;
        if (searchName != null && !searchName.isEmpty()) {
            flights = flightService.findAll(searchName);
        } else if (searchStart != null && !searchStart.isEmpty() && searchEnd != null && !searchEnd.isEmpty()) {
            Flight flight = flightService.findByStartAndEnd(searchStart, searchEnd);
            flights = (flight == null) ? Collections.emptyList() : Collections.singletonList(flight);
        } else {
            flights = flightService.findAll(null);
        }
        model.addAttribute("flights", flights);
        return "flights/list";
    }

    @GetMapping("/flights/new")
    public String showCreateForm(Model model) {
        model.addAttribute("flightDTO", new FlightCreateRequest());
        return "flights/create";
    }

    @PostMapping("/flights")
    public String create(@Valid @ModelAttribute("flightDTO") FlightCreateRequest dto, BindingResult bindingResult, RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            return "flights/create";
        }
        flightService.save(dto);
        ra.addFlashAttribute("message", "Them moi chuyen bay thanh cong!");
        return "redirect:/flights";
    }

    @GetMapping("/flights/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model, RedirectAttributes ra) {
        Flight flight = flightService.findById(id);
        if (flight != null) {
            model.addAttribute("flightDTO", flightService.toUpdateDTO(flight));
            return "flights/update";
        }
        ra.addFlashAttribute("error", "Khong tim thay chuyen bay de sua!");
        return "redirect:/flights";
    }

    @PostMapping("/flights/{id}")
    public String update(@PathVariable int id, @Valid @ModelAttribute("flightDTO") FlightUpdateRequest dto,
                         BindingResult bindingResult, RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            return "flights/update";
        }
        dto.setId(id);
        flightService.update(dto);
        ra.addFlashAttribute("message", "Cap nhat chuyen bay thanh cong!");
        return "redirect:/flights";
    }

    @PostMapping("/flights/{id}/status")
    public String updateStatus(@PathVariable int id, @RequestParam int status, RedirectAttributes ra) {
        boolean success = flightService.changeStatus(id, status);
        if (success) {
            ra.addFlashAttribute("message", "Thay doi trang thai thanh cong!");
        } else {
            ra.addFlashAttribute("error", "Khong the thay doi trang thai cho chuyen bay da hoan thanh!");
        }
        return "redirect:/flights";
    }
}