package com.example.map;

/**
 * CURRENT STATE (BROKEN ON PURPOSE):
 * Each marker owns a private MarkerStyle created via 'new'.
 * This means identical styles are duplicated across thousands of markers.
 *
 * TODO (student):
 * - Store intrinsic state as a shared MarkerStyle obtained from MarkerStyleFactory.
 * - Keep only extrinsic state here: lat, lng, label.
 */
public class MapMarker {

    private final double lat;
    private final double lng;
    private final String label;
    private final MarkerStyle style;

    public MapMarker(double lat, double lng, String label, MarkerStyle style) {
        this.lat = lat;
        this.lng = lng;
        this.label = label;
        this.style = style;  // shared reference, NOT a new object
    }

    public double getLat() { return lat; }
    public double getLng() { return lng; }
    public String getLabel() { return label; }
    public MarkerStyle getStyle() { return style; }
}

/*What: Change the constructor so it receives a pre-built MarkerStyle instead of raw style fields.

Why: MapMarker should no longer be responsible for creating styles. It should only hold:

Extrinsic state (unique per marker): lat, lng, label
Intrinsic state (shared reference): MarkerStyle
File: MapMarker.java

Change: The constructor goes from 7 parameters to 4: */