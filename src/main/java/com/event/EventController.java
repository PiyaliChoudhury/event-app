package com.event;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import com.event.model.Registration;

@Controller
public class EventController {

    // 🔹 store registrations (temporary memory)
    private List<Registration> registrations = new ArrayList<>();

    // 🔹 HOME PAGE (Thymeleaf)
    @GetMapping("/")
    public String home(Model model) {

        List<Event> events = List.of(
                new Event("🎤 Music Night", "10 May", "Chennai", "https://picsum.photos/300?1"),
                new Event("💻 Tech Fest", "15 May", "Bangalore", "https://picsum.photos/300?2"),
                new Event("🚀 Startup Meetup", "20 May", "Hyderabad", "https://picsum.photos/300?3")
        );

        model.addAttribute("events", events);
        return "index";
    }

    // 🔹 REGISTER API (called from JS)
    @PostMapping("/register")
    @ResponseBody
    public String register(@RequestBody Registration r) {
        registrations.add(r);
        return "Registered successfully for " + r.getEvent();
    }

    // 🔹 VIEW ALL REGISTRATIONS (optional)
    @GetMapping("/all")
    @ResponseBody
    public List<Registration> getAll() {
        return registrations;
    }
}