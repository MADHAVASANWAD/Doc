package com.dco.controller;

import com.dco.entity.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dco")
public class PageController {

    @GetMapping("/selectAccount")
    public String selectAccount(){
        System.out.println("inside pagecontroller selectAccount");
        return "selectAccount";
    }

    @GetMapping("/addressDetails")
    public String addressDetails(Model model){
        System.out.println("inside pagecontroller addressDetails");
        model.addAttribute("addressDTO",new AddressDTO());
        return "addressDetails";
    }

    @GetMapping("/basicVerification")
    public String basicVerification(Model model) {
        model.addAttribute("userProfile", new UserProfile());
        System.out.println("inside pagecontroller basicVerification");
        return "basicVerification";
    }

    @GetMapping("/createUsernameAndPassword")
    public String createUsernameAndPassword(Model model){
        model.addAttribute("createUser",new User());
        return "createUsernameAndPassword";
    }

    @GetMapping("/documentDetails")
    public String documentDetails(Model model){
        model.addAttribute("document", new UserProfile());
        return "documentDetails";
    }

    @GetMapping("/otpVerification")
    public String otpVerification(Model model){
        model.addAttribute("otp",new Otp());
        System.out.println("inside pagecontroller otpVerification");
        return "otpVerification";
    }

    @GetMapping("/personalDetails")
    public String personalDetails(Model model){
        System.out.println("inside pagecontroller personalDetails");
        model.addAttribute("personalDetails", new UserProfile());
        return "personalDetails";
    }

    @GetMapping("/errorPage")
    public String error(){
        System.out.println("inside pagecontroller errorPage ");
        return "errorPage";
    }

    @GetMapping("/dashboard")
    public String getdashboard(){
        System.out.println("inside pagecontroller  getdashboard ");
        return "dashboard";
    }





}
