package com.example.ofos.service;

import com.example.ofos.entity.Address;
import com.example.ofos.entity.User;
import com.example.ofos.repository.AddressRepository;
import com.example.ofos.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public Address addAddress(String email, Address payload) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // If new address is default, clear other defaults
        if (payload.isDefault()) {
            List<Address> existing = addressRepository.findByUser(user);
            for (Address a : existing) {
                if (a.isDefault()) {
                    a.setDefault(false);
                    addressRepository.save(a);
                }
            }
        }

        payload.setUser(user);
        return addressRepository.save(payload);
    }

    public List<Address> getAddresses(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return addressRepository.findByUser(user);
    }

    public Address updateAddress(String email, Long addressId, Address payload) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        if (!address.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not authorized to update this address");
        }

        if (payload.getLabel() != null) address.setLabel(payload.getLabel());
        if (payload.getHouseNo() != null) address.setHouseNo(payload.getHouseNo());
        if (payload.getStreet() != null) address.setStreet(payload.getStreet());
        if (payload.getCity() != null) address.setCity(payload.getCity());
        if (payload.getState() != null) address.setState(payload.getState());
        if (payload.getPincode() != null) address.setPincode(payload.getPincode());

        // handle default toggle
        if (payload.isDefault()) {
            List<Address> existing = addressRepository.findByUser(user);
            for (Address a : existing) {
                if (a.isDefault()) {
                    a.setDefault(false);
                    addressRepository.save(a);
                }
            }
            address.setDefault(true);
        }

        return addressRepository.save(address);
    }

    @Transactional
    public void deleteAddress(String email, Long addressId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        if (!address.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not authorized to delete this address");
        }

        addressRepository.delete(address);
    }

    public Address setDefault(String email, Long addressId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Address> existing = addressRepository.findByUser(user);
        for (Address a : existing) {
            if (a.isDefault()) {
                a.setDefault(false);
                addressRepository.save(a);
            }
        }

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));
        address.setDefault(true);
        return addressRepository.save(address);
    }
}