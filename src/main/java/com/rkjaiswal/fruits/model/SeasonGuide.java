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
public class SeasonGuide {
    private String id;            // summer, monsoon, winter, all-season, exotic
    private String label;
    private String months;
    private String emoji;
    private String heading;
    private String funnyLine;
    private String accentColor;
    private List<String> bestFruits;
    private List<String> freshnessTips;
}
