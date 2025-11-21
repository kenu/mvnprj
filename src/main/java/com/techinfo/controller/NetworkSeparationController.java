package com.techinfo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NetworkSeparationController {

    @GetMapping("/network-separation")
    public String networkSeparation(Model model) {
        model.addAttribute("title", "망분리");
        return "network-separation";
    }
}
