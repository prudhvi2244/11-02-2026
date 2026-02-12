package com.in.controller;

import com.in.dto.Contact;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Date;
import java.util.List;

@Controller
public class WebsiteController {

    /*
       localhost:9999/home
     */

    @GetMapping(value = "/home")
    public String getHomePage(Model model){
            model.addAttribute("dt",new Date());
            return "home";
    }

    @GetMapping(value = "/about")
    public String getAboutPage(){
        return "about";
    }

    @GetMapping(value = "/services")
    public String getServicesPage(Model model){
        List<String> servicesList=List.of("CSE","IT","ECE","EEE","MECHANICAL");
        model.addAttribute("services",servicesList);
        return "services";
    }

    @GetMapping(value = "/contact")
    public String getContactPage(Model model){
        model.addAttribute("contact",new Contact());
        return "contact";

   }
    @PostMapping(value = "/contact")
    public String captureForm(@Valid @ModelAttribute Contact contact, BindingResult result, Model model){
        if(result.hasErrors()){
            return "contact";
        }
        model.addAttribute("message","Form Submitted Successfully");
        model.addAttribute("contact",contact);
        return "success";

    }



}
