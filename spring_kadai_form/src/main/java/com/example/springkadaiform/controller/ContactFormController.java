package com.example.springkadaiform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.springkadaiform.form.ContactForm;

@Controller
public class ContactFormController {
	@GetMapping("/form")
    public String adminUser(Model model) {

        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }

        return "contactFormView";
	}
	
	@PostMapping("/confirm")
    public String confirmForm(@Validated @ModelAttribute ContactForm contactForm, BindingResult result) {
        // バリデーションNGの場合は元のフォーム画面を返す
        if (result.hasErrors()) {
            return "contactFormView";
        }
        // バリデーションOKの場合は確認画面を表示
        return "confirmView";
    }
	

}