package com.dco.controller;

import com.dco.entity.Otp;
import com.dco.service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class VerificationTokenController {

    @Autowired
    private VerificationService verificationService;

    @PostMapping("/verifyOtp")
    public String verifyForm(@ModelAttribute("otp") Otp otp) {
        return verificationService.verifyToken(otp);

    }


}
