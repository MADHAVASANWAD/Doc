package com.dco.controller;

import com.dco.entity.Address;
import com.dco.entity.AddressDTO;
import com.dco.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping("/insertAddress")
    public String insertAddress(@ModelAttribute("address") AddressDTO address) {
        return addressService.insertAddress(address);

    }
}
