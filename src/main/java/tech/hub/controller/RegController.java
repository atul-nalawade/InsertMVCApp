package tech.hub.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import tech.hub.Repository.RegRepo;
import tech.hub.model.Register;

@Controller
public class RegController {

    @Autowired
    private RegRepo repo;

    @RequestMapping(value="/", method=RequestMethod.GET)  
    public String regPage()
    {
        return "Register";  
    }

    @RequestMapping(value="/save", method=RequestMethod.POST)
    public String saveReg(Register reg, Map<String, Register> map)
    {
        repo.save(reg);      // Save data into database

        map.put("r", reg);   // Send data to welcome.jsp

        return "welcome";
    }
}