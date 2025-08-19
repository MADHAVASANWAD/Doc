package com.dco.service;

import com.dco.entity.Otp;
import com.dco.entity.UserProfile;
import com.dco.entity.VerificationToken;
import com.dco.repository.UserProfileRepository;
import com.dco.repository.VerificationTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@Service
public class VerificationService {
    @Autowired
    private VerificationTokenRepository verificationTokenRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    public int userProfileId;

    public void sendVarificationTokenToPhone(int id) {
        userProfileId = id;
        System.out.println("inside VerificationService  sendVarificationTokenToPhone method");

        int random = (int) (Math.random() * 900000) + 100000;
        String phoneotp = String.valueOf(random);
        System.out.println("inside VerificationService  sendVarificationTokenToPhone otp genereted");

        VerificationToken token = new VerificationToken();

        token.setToken(phoneotp);
        token.setType("phone");
        token.setStatus(true);
        token.setExpiry_date(String.valueOf(LocalDate.now()));
        token.setUser_profile_id(id);

        System.out.println("inside VerificationService  sendVarificationTokenToPhone value set in phone");
        verificationTokenRepository.save(token);
        System.out.println("your phone otp : " + phoneotp);

    }

    public void sendVarificationTokenToEmail(int id) {
        System.out.println("inside VerificationService  sendVarificationTokenToPhone method");
        int random = (int) (Math.random() * 900000) + 100000;
        String emailotp = String.valueOf(random);
        System.out.println("inside VerificationService  sendVarificationTokenToPhone otp genereted");
        VerificationToken token = new VerificationToken();
        token.setToken(emailotp);
        token.setType("Email");
        token.setStatus(true);
        token.setExpiry_date(String.valueOf(LocalDate.now()));
        token.setUser_profile_id(id);
        System.out.println("inside VerificationService  sendVarificationTokenToPhone value set in email");
        verificationTokenRepository.save(token);
        System.out.println("your Email otp : " + emailotp);

    }


    public boolean verifyPhoneToken(Otp otp) {
        int id = userProfileId ;
        System.out.println("inside VerificationService verifyPhoneToken");
        String phoneotp = otp.getPhoneotp1() + "" + otp.getPhoneotp2() + "" + otp.getPhoneotp3() + "" + otp.getPhoneotp4() + "" + otp.getPhoneotp5() + "" + otp.getPhoneotp6();
        System.out.println("phoneotp : " + phoneotp);
        System.out.println("userProfileId : "+ userProfileId);
        List<VerificationToken> tokenList = verificationTokenRepository.findByUser_profile_id(id);
        VerificationToken token = null;
        for (VerificationToken t : tokenList) {
            if (t.getType().equalsIgnoreCase("phone")) {
                token = t;
            }
        }
        System.out.println("token object findByTypeAndUser_profile_id : " + token);
        System.out.println("token form database : " + token);
        if (token.getToken().equalsIgnoreCase(phoneotp) && token.getType().equalsIgnoreCase("phone")) {
            System.out.println("successfully phoneotp verified.....");
            VerificationToken status = verificationTokenRepository.findById(token.getId()).orElseThrow();
            status.setStatus(false);
                verificationTokenRepository.save(status);
            return true;
        }
        return false;
    }

    public boolean verifyEmailToken(Otp otp) {
        int id = userProfileId ;
        System.out.println("inside VerificationService verifyEmailToken");
        String emailotp = otp.getEmailOtp1() + "" + otp.getEmailOtp2() + "" + otp.getEmailOtp3() + "" + otp.getEmailOtp4() + "" + otp.getEmailOtp5() + "" + otp.getEmailOtp6();
        System.out.println("emailotp : " + emailotp);
        System.out.println("userProfileId : "+ userProfileId);
        List<VerificationToken> tokenList = verificationTokenRepository.findByUser_profile_id(id);
        VerificationToken token = null;
        for (VerificationToken t : tokenList) {
            if (t.getType().equalsIgnoreCase("email")) {
                token = t;
            }
        }
        System.out.println("token object findByTokenAndType : " + token);
        if (token.getToken().equalsIgnoreCase(emailotp) && token.getType().equalsIgnoreCase("email")) {
            System.out.println("successfully emailotp verified.....");
            VerificationToken status = verificationTokenRepository.findById(token.getId()).orElseThrow();
            status.setStatus(false);
            verificationTokenRepository.save(status);
            return true;

        }
        return false;
    }

    public String verifyToken(Otp otp) {
        boolean phone = verifyPhoneToken(otp);
        boolean email = verifyEmailToken(otp);

        if (phone && email) {
            System.out.println("inside if block before personalDetails url redirect ..");
            UserProfile up = userProfileRepository.findById(userProfileId).orElseThrow();
            up.setEmail_verified(true);
            up.setPhone_verified(true);
            userProfileRepository.save(up);


            return "redirect:/dco/personalDetails";
        }
        System.out.println("inside if block before errorPage url redirect ..");
        return "redirect:/dco/errorPage";

    }

}
