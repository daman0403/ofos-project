package com.example.ofos.controller;

import com.example.ofos.entity.Profile;
import com.example.ofos.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public Profile getProfile(Authentication auth) {
        return profileService.getProfileByEmail(auth.getName());
    }

    @PutMapping("/update")
    public Profile updateProfile(Authentication auth, @RequestBody Profile payload) {
        return profileService.updateProfile(auth.getName(), payload);
    }
}