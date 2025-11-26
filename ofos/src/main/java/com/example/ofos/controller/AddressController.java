package com.example.ofos.controller;

import com.example.ofos.entity.Address;
import com.example.ofos.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public Address addAddress(Authentication auth, @RequestBody Address payload) {
        return addressService.addAddress(auth.getName(), payload);
    }

    @GetMapping
    public List<Address> getAddresses(Authentication auth) {
        return addressService.getAddresses(auth.getName());
    }

    @PutMapping("/{id}")
    public Address updateAddress(Authentication auth, @PathVariable("id") Long id, @RequestBody Address payload) {
        return addressService.updateAddress(auth.getName(), id, payload);
    }

    @DeleteMapping("/{id}")
    public String deleteAddress(Authentication auth, @PathVariable("id") Long id) {
        addressService.deleteAddress(auth.getName(), id);
        return "Deleted";
    }

    @PutMapping("/{id}/default")
    public Address setDefault(Authentication auth, @PathVariable("id") Long id) {
        return addressService.setDefault(auth.getName(), id);
    }
}