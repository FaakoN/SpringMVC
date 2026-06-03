package com.example.spingMVC.controller;


import com.example.spingMVC.model.Contact;
import com.example.spingMVC.service.ContactsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequiredArgsConstructor
public class MainController {
    private final ContactsService service;

    @GetMapping("/contacts")
    public String getContacts(Model model){
        model.addAttribute("contacts", service.findAll());
        return "contacts";
    }

    @GetMapping("/contacts/add")
    public String showCreateContacts(Model model){
        model.addAttribute("contact", new Contact());
        return "contact-form";
    }

    @PostMapping("contacts/save")
    public String saveContact(@ModelAttribute Contact contact){
        service.save(contact);


        return "redirect:/contacts";
    }

    @GetMapping("contacts/edit/{id}")
    public String showEditForm(@PathVariable Long id,Model model){
        Contact contact = service.findById(id);
        if (contact != null){
            model.addAttribute("contact", contact);
            return "contact-form";
        }
        return "redirect:/contacts";
    }

    @GetMapping("contacts/delete/{id}")
    public String deleteById(@PathVariable Long id){
        service.deleteById(id);
        return "redirect:/contacts";
    }
}
