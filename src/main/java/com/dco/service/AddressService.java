package com.dco.service;

import com.dco.entity.Address;
import com.dco.entity.AddressDTO;
import com.dco.entity.Addressess;
import com.dco.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {
    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private AddressessRepository addressessRepository;

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private StateRepository stateRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VerificationService verificationService;


    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private UserService userService;


    public String insertAddress(AddressDTO p) {
        p.getAddress().setUser_profile_id(verificationService.userProfileId);
        p.getAddress2().setUser_profile_id(verificationService.userProfileId);

        Address a1 = addressRepository.save(p.getAddress());
        Address a2 = addressRepository.save(p.getAddress2());


       AddressDTO addressDTO = new AddressDTO();
       addressDTO.setAddress(a1);
       addressDTO.setAddress2(a2);
       userService.Addressess(addressDTO);

        if (a1.equals("null") && a2.equals("null")) {
            return "redirect:/dco/errorPage";
        }
        return "redirect:/dco/documentDetails";
    }




}
