package com.bib.ojt.system.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @GetMapping({"/", "/user/dashboard"})
    public ModelAndView home() {
        ModelAndView view = new ModelAndView("index");
        return view;
    }
}
