package com.techinfo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MavenController {

    @GetMapping("/maven")
    public String maven(Model model) {
        model.addAttribute("title", "Maven");
        return "maven";
    }
}
