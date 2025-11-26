package com.example.ofos.service;

import com.example.ofos.entity.Profile;
import com.example.ofos.entity.User;
import com.example.ofos.repository.ProfileRepository;
import com.example.ofos.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public Profile getProfileByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return profileRepository.findByUser(user).orElse(null);
    }

    public Profile updateProfile(String email, Profile payload) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Profile profile = profileRepository.findByUser(user).orElseGet(() -> {
            Profile p = new Profile();
            p.setUser(user);
            return p;
        });

        if (payload.getFullName() != null) profile.setFullName(payload.getFullName());
        if (payload.getPhone() != null) profile.setPhone(payload.getPhone());
        if (payload.getGender() != null) profile.setGender(payload.getGender());
        if (payload.getAvatarUrl() != null) profile.setAvatarUrl(payload.getAvatarUrl());

        return profileRepository.save(profile);
    }
}