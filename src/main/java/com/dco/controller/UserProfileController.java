package com.dco.controller;

import com.dco.entity.UserProfile;
import com.dco.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Controller
public class UserProfileController {

    @Autowired
    private UserProfileService userProfileService;

    @PostMapping("/userProfile")
    public String userProfile(@ModelAttribute("UserProfile") UserProfile userProfile) {
        System.out.println("inside UserProfileController userProfile");
        return userProfileService.validationOfNewUser(userProfile);

    }

    @PostMapping("/savePersonalInfo")
    public String savePersonalInfo(@ModelAttribute("personalDetails") UserProfile userProfile) {
        System.out.println("inside UserProfileController savePersonalInfo");
        return userProfileService.updatePersonalDetails(userProfile);
    }

    @PostMapping("/submitDocuments")
    public String submitDocuments(@RequestParam Map<String, MultipartFile> files) {
        System.out.println("inside UserProfileController savePersonalInfo");
        return userProfileService.updateDocumentDetails(files);
    }



}
