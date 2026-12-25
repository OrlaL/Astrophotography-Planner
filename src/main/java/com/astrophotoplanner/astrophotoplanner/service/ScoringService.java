package com.astrophotoplanner.astrophotoplanner.service;

public class ScoringService {

    public double calculateScore(
            double cloudCover,
            double moonIllumination,
            double darknessHours,
            double weatherScore) {

        double cloudScore = 100 - cloudCover;
        double moonScore = 100 - moonIllumination;

        double darknessScore = Math.min(
                darknessHours / 8 * 100, 100);

        return (cloudScore * 0.35)
                + (moonScore * 0.25)
                + (darknessScore * 0.25)
                + (weatherScore * 0.15);
    }

    public String generateRecommendation(double score) {

        if (score >= 80) {
            return "Excellent conditions";
        } else if (score >= 60) {
            return "Good conditions";
        } else if (score >= 40) {
            return "Moderate conditions";
        } else {
            return "Poor conditions";
        }
    }
}
