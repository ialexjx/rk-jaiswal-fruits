package com.rkjaiswal.fruits.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FruitItem {
    private String id;
    private String nameHindi;
    private String nameEnglish;
    private String emoji;
    private String category;      // regular, seasonal, exotic, specialty
    private String categoryLabel;
    private String season;        // summer, monsoon, winter, all-season, imported
    private String unitDefault;   // kg, दर्जन (dozen), पीस (piece), बॉक्स (box), पेटी (crate)
    private String badge;
    private String badgeColor;    // amber, emerald, rose, purple, sky
    private String tagline;       // funny/friendly Hindi-Hinglish one-liner
    private String pickTip;       // kaise pehchanein asli meetha fal
    private boolean featured;
}
