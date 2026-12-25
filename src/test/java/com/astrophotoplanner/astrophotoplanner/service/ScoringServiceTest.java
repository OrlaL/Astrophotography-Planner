package com.astrophotoplanner.astrophotoplanner.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ScoringServiceTest {

    private final ScoringService service = new ScoringService();

    @Test
    void perfectConditionsShouldGive100() {

        double score = service.calculateScore(
                0, 0, 8, 100);

        assertEquals(100, score, 0.01);
    }

    @Test
    void poorConditionsShouldGiveLowScore() {

        double score = service.calculateScore(
                100, 100, 0, 0);

        assertEquals(0, score, 0.01);
    }

    @Test
    void excellentScoreShouldGiveCorrectRecommendation() {

        String recommendation = service.generateRecommendation(90);

        assertEquals("Excellent conditions", recommendation);
    }
}
