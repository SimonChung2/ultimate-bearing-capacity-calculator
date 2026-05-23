package com.simon.geotechcalculator; //Tells java this file belongs to com.simon.geotechcalculator package

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller //springboot annnotation that this is a controller
public class CalculatorController {
    
    @GetMapping("/") //whenever a request is made to this route "/", do the following:
    public String showCalculator() {
        return "calculator"; //tells SpringBoot load calculator.html from src/main/resources/templates
    }
    
    @PostMapping("/calculate")
    public String calculateBearingCapacity(
        @RequestParam double cohesion,
        @RequestParam double nc,
        @RequestParam double unitWeight,
        @RequestParam double depth,
        @RequestParam double nq,
        @RequestParam double footingWidth,
        @RequestParam double ny,
        Model model
    ) {
        double result = BearingCapacityCalculator.calculateBearingCapacity(cohesion, nc, unitWeight, depth, nq, footingWidth, ny);
        
        model.addAttribute("result", result);

        return "calculator";
    }
    
}
