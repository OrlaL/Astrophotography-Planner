package com.astrophotoplanner.astrophotoplanner.model;

public class NightReport {

    private String locationName;
    private double cloudCover;
    private double moonIllumination;
    private double darknessHours;
    private double suitabilityScore;
    private String recommendation;

    public NightReport(String locationName, double cloudCover,
                       double moonIllumination, double darknessHours,
                       double suitabilityScore, String recommendation) {

        this.locationName = locationName;
        this.cloudCover = cloudCover;
        this.moonIllumination = moonIllumination;
        this.darknessHours = darknessHours;
        this.suitabilityScore = suitabilityScore;
        this.recommendation = recommendation;
    }

    public String getLocationName() {
        return locationName;
    }

    public double getCloudCover() {
        return cloudCover;
    }

    public double getMoonIllumination() {
        return moonIllumination;
    }

    public double getDarknessHours() {
        return darknessHours;
    }

    public double getSuitabilityScore() {
        return suitabilityScore;
    }

    public String getRecommendation() {
        return recommendation;
    }
}
