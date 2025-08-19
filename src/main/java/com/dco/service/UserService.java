package com.dco.service;

import com.dco.entity.*;
import com.dco.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private VerificationService verificationService;

    @Autowired
    private AddressessRepository addressessRepository;

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private StateRepository stateRepository;


    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public UserProfile getUserProfile(int id) {
        return userProfileRepository.findById(id).orElseThrow();
    }

    Addressess addressess1 = null;
    Addressess addressess2 = null;

    public void Addressess(AddressDTO u) {

        addressess1 = new Addressess();
        addressess1.setAddress(u.getAddress().getStreet());
        addressess1.setAddresstype(u.getAddress().getAddress_type());
        addressess1.setPincode(u.getAddress().getPostal_code());
        addressess1.setCityid(cityRepository.findByCityname(u.getAddress().getCity()).getId());
        addressess1.setCountryid(countryRepository.findByCountryName(u.getAddress().getCountry()).getId());
        addressess1.setStateid(stateRepository.findByStateName(u.getAddress().getState()).getId());

        addressess2 = new Addressess();
        addressess2.setAddress(u.getAddress2().getStreet());
        addressess2.setAddresstype(u.getAddress2().getAddress_type());
        addressess2.setPincode(u.getAddress2().getPostal_code());
        addressess2.setCityid(cityRepository.findByCityname(u.getAddress2().getCity()).getId());
        addressess2.setCountryid(countryRepository.findByCountryName(u.getAddress2().getCountry()).getId());
        addressess2.setStateid(stateRepository.findByStateName(u.getAddress2().getState()).getId());

    }


    public String createUser(User user) {
        User check = userRepository.save(user);
        UserProfile up = userProfileRepository.findById(verificationService.userProfileId).orElseThrow();

        if (check.equals("null")) {
            return "redirect:/dco/errorPage";
        }
        up.setStaus(true);
        up.setUser_id(check.getId());
        userProfileRepository.save(up);

        int userid = userProfileRepository.findById(verificationService.userProfileId).get().getUser_id();
        Addressess a1 = addressess1;
        Addressess a2 = addressess2;
        a1.setUser_id(userid);
        a2.setUser_id(userid);
        addressessRepository.save(a1);
        addressessRepository.save(a2);

        return "redirect:/dco/dashboard";
    }


}
