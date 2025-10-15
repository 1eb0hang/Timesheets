package  org.lebo.Timesheets.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping(value="/")
public class TestController{

    @GetMapping
    public String getHello(){
        return "index.html";
    }
}
