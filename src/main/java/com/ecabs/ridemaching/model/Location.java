package com.ecabs.ridemaching.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Location {

    private final Double x;
    private final Double y;

    public double distanceTo(Location l) {
        double dx = this.x - l.x;
        double dy = this.y - l.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
