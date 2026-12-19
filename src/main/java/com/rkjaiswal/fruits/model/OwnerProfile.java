package com.rkjaiswal.fruits.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OwnerProfile {
    private String id;
    private String name;
    private String role;
    private String badge;
    private String initials;
    private String photoPath;     // e.g. /images/rahul.jpg (user can drop real photo anytime)
    private String bio;
    private String savageQuote;
    private String specialty;
    private String phone;
    private String whatsapp;
    private String instagram;
    private String gradientClass;
    private List<String> strengths;
}
