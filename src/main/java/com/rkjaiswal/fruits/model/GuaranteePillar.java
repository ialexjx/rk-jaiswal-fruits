package com.rkjaiswal.fruits.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteePillar {
    private String title;
    private String subtitle;
    private String icon;
    private String badge;
    private String description;
}
