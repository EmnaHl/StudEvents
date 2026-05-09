package com.events.Controller;

import com.events.entity.User;
import com.events.service.eventService;
import jakarta.transaction.Transactional;
import org.springframework.ui.Model;
import com.events.service.InterestService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class EventController {

    @Autowired
    private InterestService interestService;

    @Autowired
    private eventService eventService;



    @GetMapping("/interest/{eventId}")
    public String interest(@PathVariable Long eventId,
                           HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "login";

        interestService.addInterest(user.getId(), eventId);

        return "redirect:/home";
    }

    @GetMapping("/my-interests")
    public String myInterests(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "login";
        }

        model.addAttribute("interests",
                interestService.getUserInterests(user.getId()));

        return "interests";
    }
    @Transactional
    @GetMapping("/interest/remove/{eventId}")
    public String removeInterest(@PathVariable Long eventId,
                                 HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "login";
        }

        interestService.removeInterest(user.getId(), eventId);

        return "redirect:/my-interests";
    }



    @GetMapping("/home")
    public String home(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "login";

        model.addAttribute("user", user);
        model.addAttribute("events", eventService.getAllEvents());

        return "home";
    }

    @GetMapping("/recherche")
    public String recherche(@RequestParam(required = false) String keyword,
                            HttpSession session,
                            Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "login";

        model.addAttribute("user", user);
        model.addAttribute("events",
                (keyword == null || keyword.isEmpty())
                        ? eventService.getAllEvents()
                        : eventService.searchEvents(keyword));

        model.addAttribute("keyword", keyword);

        return "recherche";
    }


}