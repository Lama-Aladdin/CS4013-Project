package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link AwardClass}: the boundary values for each
 * award classification, and the getters for each constant.
 *
 * @author Lama
 */
class AwardClassTest {

    /** Allowed difference when comparing doubles. */
    private static final double DELTA = 0.0001;

    @Test
    @DisplayName("3.30 and above is a First")
    void testFromQCA_First() {
        assertEquals(AwardClass.FIRST, AwardClass.fromQCA(3.30));
        assertEquals(AwardClass.FIRST, AwardClass.fromQCA(3.80));
        assertEquals(AwardClass.FIRST, AwardClass.fromQCA(4.00));
    }

    @Test
    @DisplayName("2.90 to 3.29 is a 2.1")
    void testFromQCA_TwoOne() {
        assertEquals(AwardClass.TWO_ONE, AwardClass.fromQCA(2.90));
        assertEquals(AwardClass.TWO_ONE, AwardClass.fromQCA(3.29));
    }

    @Test
    @DisplayName("2.50 to 2.89 is a 2.2")
    void testFromQCA_TwoTwo() {
        assertEquals(AwardClass.TWO_TWO, AwardClass.fromQCA(2.50));
        assertEquals(AwardClass.TWO_TWO, AwardClass.fromQCA(2.89));
    }

    @Test
    @DisplayName("2.00 to 2.49 is a Third")
    void testFromQCA_Third() {
        assertEquals(AwardClass.THIRD, AwardClass.fromQCA(2.00));
        assertEquals(AwardClass.THIRD, AwardClass.fromQCA(2.49));
    }

    @Test
    @DisplayName("Below 2.00 is no award")
    void testFromQCA_None() {
        assertEquals(AwardClass.NONE, AwardClass.fromQCA(1.99));
        assertEquals(AwardClass.NONE, AwardClass.fromQCA(0.00));
        assertEquals(AwardClass.NONE, AwardClass.fromQCA(-1.0));
    }

    @Test
    @DisplayName("Each class stores the correct minimum QCA")
    void testGetMinQCA() {
        assertEquals(3.30, AwardClass.FIRST.getMinQCA(), DELTA);
        assertEquals(2.90, AwardClass.TWO_ONE.getMinQCA(), DELTA);
        assertEquals(2.50, AwardClass.TWO_TWO.getMinQCA(), DELTA);
        assertEquals(2.00, AwardClass.THIRD.getMinQCA(), DELTA);
        assertEquals(0.00, AwardClass.NONE.getMinQCA(), DELTA);
    }

    @Test
    @DisplayName("Each class has the correct display name")
    void testGetDisplayName() {
        assertEquals("First class honours",
                AwardClass.FIRST.getDisplayName());
        assertEquals("Second class honours grade 1",
                AwardClass.TWO_ONE.getDisplayName());
        assertEquals("Second class honours grade 2",
                AwardClass.TWO_TWO.getDisplayName());
        assertEquals("Third class honours",
                AwardClass.THIRD.getDisplayName());
        assertEquals("No award",
                AwardClass.NONE.getDisplayName());
    }
}