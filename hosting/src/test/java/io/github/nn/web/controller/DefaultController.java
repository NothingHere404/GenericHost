package io.github.nn.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DefaultController {

    @RequestMapping("/")
    public String Index(Model model) {
        model.addAttribute("test1", "9999999");
        return "index";
    }

}
