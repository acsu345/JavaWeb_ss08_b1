package org.example.session08.bai01.controller;

import jakarta.validation.Valid;
import org.example.session08.bai01.dto.AddressDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public String updateAddress(@Valid @ModelAttribute AddressDto addressDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "update_address";
        }
        model.addAttribute("message", "Cập nhật địa chỉ thành công");
        return "update_address";
    }

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("address", new AddressDto());
        return "update_address";
    }
}