import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for GradeAnalyzer.calculateAverage.
 */
public class GradeAnalyzerTest {

    // Tolerance for comparing doubles: averages are rarely exact in binary floating point.
    private static final double DELTA = 0.001;

    // Helper: builds the ArrayList<Integer> that calculateAverage expects.
    private static ArrayList<Integer> scoresOf(Integer... values) {
        return new ArrayList<>(List.of(values));
    }

    @Test
    void calculateAverage_normalScores_returnsCorrectAverage() {
        ArrayList<Integer> scores = scoresOf(80, 90, 70);
        assertEquals(80.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_singleScore_returnsThatScore() {
        ArrayList<Integer> scores = scoresOf(85);
        assertEquals(85.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_emptyList_returnsZero() {
        ArrayList<Integer> scores = new ArrayList<>();
        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_allSameScores_returnsThatScore() {
        ArrayList<Integer> scores = scoresOf(75, 75, 75, 75);
        assertEquals(75.0, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    @Test
    void calculateAverage_nonWholeResult_keepsDecimalPart() {
        // 90 + 85 = 175, 175 / 2 = 87.5 -- catches accidental integer division.
        ArrayList<Integer> scores = scoresOf(90, 85);
        assertEquals(87.5, GradeAnalyzer.calculateAverage(scores), DELTA);
    }

    // ---- Additional test (Step 7) ----
    @Test
    void calculateAverage_tenScores_returnsExactAverage() {
        // 95 + 88 + 72 + 64 + 100 + 59 + 83 + 91 + 77 + 18 = 747, 747 / 10 = 74.7
        ArrayList<Integer> scores = scoresOf(95, 88, 72, 64, 100, 59, 83, 91, 77, 18);
        assertEquals(74.7, GradeAnalyzer.calculateAverage(scores), DELTA);
    }
}
