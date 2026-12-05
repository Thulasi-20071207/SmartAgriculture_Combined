package com.smartagriculture;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {

        model.addAttribute("soilMoisture", "--");
        model.addAttribute("temperature", "--");
        model.addAttribute("humidity", "--");
        model.addAttribute("pumpStatus", "OFF");

        return "dashboard";
    }
}