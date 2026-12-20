package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Lab 16 - TicketPricing unit tests.
 * Original starter tests are retained; 20 specification tests are added.
 */
class TicketPricingTest {

    private final TicketPricing tp = new TicketPricing();

    // Original 8 starter tests

    @Test
    @DisplayName("Original: toddler free")
    void toddlerFree() {
        assertEquals(0, tp.basePrice(3));
    }

    @Test
    @DisplayName("Original: child price")
    void childPrice() {
        assertEquals(5000, tp.basePrice(12));
    }

    @Test
    @DisplayName("Original: adult price")
    void adultPrice() {
        assertEquals(10000, tp.basePrice(30));
    }

    @Test
    @DisplayName("Original: senior price")
    void seniorPrice() {
        assertEquals(4000, tp.basePrice(70));
    }

    @Test
    @DisplayName("Original: negative age throws exception")
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("Original: zero group throws exception")
    void zeroGroupThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("Original: weekend costs more")
    void weekendCostsMore() {
        assertTrue(tp.finalPrice(30, true, 1)
                > tp.finalPrice(30, false, 1));
    }

    @Test
    @DisplayName("Original: group discount weekday")
    void groupDiscountWeekday() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    // 20 additional specification-based tests

    @Test
    @DisplayName("T1: age below zero throws exception")
    void ageBelowZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("T2: age zero is free")
    void ageZeroIsFree() {
        assertEquals(0, tp.basePrice(0));
    }

    @Test
    @DisplayName("T3: age five is free")
    void ageFiveIsFree() {
        assertEquals(0, tp.basePrice(5));
    }

    @Test
    @DisplayName("T4: age six costs 5000")
    void ageSixCosts5000() {
        assertEquals(5000, tp.basePrice(6));
    }

    @Test
    @DisplayName("T5: age seventeen costs 5000")
    void ageSeventeenCosts5000() {
        assertEquals(5000, tp.basePrice(17));
    }

    @Test
    @DisplayName("T6: age eighteen costs 10000")
    void ageEighteenCosts10000() {
        assertEquals(10000, tp.basePrice(18));
    }

    @Test
    @DisplayName("T7: age sixty-four costs 10000")
    void ageSixtyFourCosts10000() {
        assertEquals(10000, tp.basePrice(64));
    }

    @Test
    @DisplayName("T8: age sixty-five costs 4000")
    void ageSixtyFiveCosts4000() {
        assertEquals(4000, tp.basePrice(65));
    }

    @Test
    @DisplayName("T9: age 120 costs 4000")
    void age120Costs4000() {
        assertEquals(4000, tp.basePrice(120));
    }

    @Test
    @DisplayName("T10: age above 120 throws exception")
    void ageAbove120Throws() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @Test
    @DisplayName("T11: weekday adult price is 10000")
    void weekdayAdultPrice() {
        assertEquals(10000, tp.finalPrice(30, false, 1));
    }

    @Test
    @DisplayName("T12: weekend adult price is 12000")
    void weekendAdultPrice() {
        assertEquals(12000, tp.finalPrice(30, true, 1));
    }

    @Test
    @DisplayName("T13: group of nine has no discount")
    void groupOfNineHasNoDiscount() {
        assertEquals(10000, tp.finalPrice(30, false, 9));
    }

    @Test
    @DisplayName("T14: group of ten gets 15 percent discount")
    void groupOfTenGetsDiscount() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @Test
    @DisplayName("T15: weekend increase comes before group discount")
    void weekendGroupDiscountOrder() {
        assertEquals(10200, tp.finalPrice(30, true, 10));
    }

    @Test
    @DisplayName("T16: group size zero throws exception")
    void groupSizeZeroThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("T17: negative group size throws exception")
    void negativeGroupSizeThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> tp.finalPrice(30, false, -1));
    }

    @Test
    @DisplayName("T18: child weekend price is 6000")
    void childWeekendPrice() {
        assertEquals(6000, tp.finalPrice(12, true, 1));
    }

    @Test
    @DisplayName("T19: senior weekend price is 4800")
    void seniorWeekendPrice() {
        assertEquals(4800, tp.finalPrice(70, true, 1));
    }

    @Test
    @DisplayName("T20: free child remains free with weekend and group")
    void freeChildRemainsFree() {
        assertEquals(0, tp.finalPrice(3, true, 10));
    }
}
