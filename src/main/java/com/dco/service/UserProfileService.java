package com.dco.service;

import com.dco.entity.Addressess;
import com.dco.entity.User;
import com.dco.entity.UserProfile;
import com.dco.repository.AddressessRepository;
import com.dco.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class UserProfileService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private VerificationService verificationService;

    @Autowired
    private AddressessRepository  addressessRepository;


    public String validationOfNewUser(UserProfile userProfile) {
        System.out.println("inside UserProfileService validationOfNewUser");
        List<UserProfile> userProfileList = userProfileRepository.findAll();
        System.out.println(userProfile.toString());
        System.out.println(userProfileList.toString());
        boolean check = false;
        for (UserProfile u : userProfileList) {
            if (u.equals(userProfile.getPhone())) {
                check = true;
            } else if (u.equals(userProfile.getEmail())) {
                check = true;
            } else if (u.equals(userProfile.getPan_card())) {
                check = true;
            }

        }
        System.out.println("inside UserProfileService validationOfNewUser after for loop");
        if (check) {
            System.out.println("user is already exist ....");
            return "redirect:/dco/errorPage";
        } else {
            userProfileRepository.save(userProfile);
            System.out.println("userprofile object saved..");

        }

        UserProfile userProfile1 = userProfileRepository.findByEmail(userProfile.getEmail());
        System.out.println("getting userprofile using email : " + userProfile1.toString());

        verificationService.sendVarificationTokenToPhone(userProfile1.getId());
        verificationService.sendVarificationTokenToEmail(userProfile1.getId());
        System.out.println("inside UserProfileService validationOfNewUser after sending token");
        System.out.println("you are eligible to create account..");
        return "redirect:/dco/otpVerification";

    }

    public String updatePersonalDetails(UserProfile u) {
        UserProfile userProfile = userProfileRepository.findById(verificationService.userProfileId).orElseThrow(() -> new IllegalArgumentException("user not found with this id"));
        userProfile.setFirst_name(u.getFirst_name());
        userProfile.setMiddle_name(u.getMiddle_name());
        userProfile.setLast_name(u.getLast_name());
        userProfile.setDob(u.getDob());
        userProfile.setGender(u.getGender());

        UserProfile check = userProfileRepository.save(userProfile);

        if (check.equals("null")) {
            return "redirect:/dco/errorPage";
        }
        return "redirect:/dco/addressDetails";
    }


    public String updateDocumentDetails(Map<String, MultipartFile> u) {
        UserProfile up = userProfileRepository.findById(verificationService.userProfileId).orElseThrow(() -> new IllegalArgumentException("user not found with this id "));

        System.out.println("up object :" + up);

        try {
            if (!u.isEmpty()) {
                System.out.println("inside try ------------");
                for (Map.Entry<String, MultipartFile> fileEntry : u.entrySet()) {
                    String key = fileEntry.getKey();
                    System.out.println("key : " + key);
                    MultipartFile file = (MultipartFile) fileEntry.getValue();
                    System.out.println("file : " + file);

                    if (file.isEmpty()) {
                        continue;
                    }

                    byte[] bytes = file.getBytes();
                    System.out.println("---------------------------");

                    if ((key).equalsIgnoreCase("aadhar")) {
                        up.setAadhar_card_docs(bytes);
                        System.out.println("aadhar uploaded......");
                    } else if ((key).equalsIgnoreCase("pan")) {
                        up.setPancard_docs(bytes);
                        up.setPancard_verified(true);
                        System.out.println("pan uploaded......");
                    } else if ((key).equalsIgnoreCase("address")) {
                        up.setAaddress_verification_docs(bytes);
                        System.out.println("address uploaded......");
                    } else if ((key).equalsIgnoreCase("signature")) {
                        up.setSignature_docs(bytes);
                        System.out.println("signature uploaded......");
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        UserProfile x = userProfileRepository.save(up);

        System.out.println(x.getSignature_docs() + "---------" + x.getFirst_name());
        return "redirect:/dco/createUsernameAndPassword";
    }
}
