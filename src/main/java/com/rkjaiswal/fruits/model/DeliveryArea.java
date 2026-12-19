package com.rkjaiswal.fruits.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryArea {
    private String name;
    private String hindiName;
    private String districtNote;
    private String badge;
    private String funnyLine;
}
