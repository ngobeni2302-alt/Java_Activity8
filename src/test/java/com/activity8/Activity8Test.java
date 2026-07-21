package com.activity8;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Activity8Test {

    Conditionals c = new Conditionals();

    // --- EASY TESTS ---
    @Test public void testIsEligibleToDrive() {
        assertTrue(c.isEligibleToDrive(21));
        assertTrue(c.isEligibleToDrive(25));
        assertFalse(c.isEligibleToDrive(20));
    }

    @Test public void testIsFreezing() {
        assertTrue(c.isFreezing(0));
        assertTrue(c.isFreezing(-5));
        assertFalse(c.isFreezing(1));
    }

    @Test public void testCheckSpeeding() {
        assertEquals("Speeding Warning", c.checkSpeeding(125));
        assertEquals("Normal Speed", c.checkSpeeding(120));
        assertEquals("Normal Speed", c.checkSpeeding(80));
    }

    @Test public void testEvaluateInspectionScore() {
        assertEquals("Passed", c.evaluateInspectionScore(60));
        assertEquals("Passed", c.evaluateInspectionScore(85));
        assertEquals("Failed", c.evaluateInspectionScore(59));
    }

    @Test public void testIsFuelLow() {
        assertTrue(c.isFuelLow(9));
        assertFalse(c.isFuelLow(10));
        assertFalse(c.isFuelLow(50));
    }

    // --- MEDIUM TESTS ---
    @Test public void testGetCargoTier() {
        assertEquals("Light", c.getCargoTier(50.0));
        assertEquals("Medium", c.getCargoTier(100.0));
        assertEquals("Medium", c.getCargoTier(500.0));
        assertEquals("Heavy", c.getCargoTier(500.1));
    }

    @Test public void testIsValidAisle() {
        assertTrue(c.isValidAisle(25, true));
        assertFalse(c.isValidAisle(25, false));
        assertFalse(c.isValidAisle(0, true));
        assertFalse(c.isValidAisle(51, true));
    }

    @Test public void testGetAccessCode() {
        assertEquals(1, c.getAccessCode("Truck"));
        assertEquals(2, c.getAccessCode("Van"));
        assertEquals(3, c.getAccessCode("Sedan"));
        assertEquals(0, c.getAccessCode("Bicycle"));
    }

    @Test public void testQualifiesForTollDiscount() {
        assertTrue(c.qualifiesForTollDiscount(true, false));
        assertTrue(c.qualifiesForTollDiscount(false, true));
        assertTrue(c.qualifiesForTollDiscount(true, true));
        assertFalse(c.qualifiesForTollDiscount(false, false));
    }

    @Test public void testClassifySpeedPerformance() {
        assertEquals("Below Target", c.classifySpeedPerformance(50, 60));
        assertEquals("On Target", c.classifySpeedPerformance(60, 60));
        assertEquals("Above Target", c.classifySpeedPerformance(70, 60));
    }

    // --- HARD TESTS ---
    @Test public void testCanDispatchShipment() {
        assertTrue(c.canDispatchShipment(true, true, 8000, false));
        assertTrue(c.canDispatchShipment(true, true, 12000, true));
        assertFalse(c.canDispatchShipment(true, true, 12000, false));
        assertFalse(c.canDispatchShipment(false, true, 5000, true));
    }

    @Test public void testCalculateTripCost() {
        assertEquals(160.0, c.calculateTripCost("VIP", 100), 0.01);
        assertEquals(180.0, c.calculateTripCost("REGULAR", 100), 0.01); // 100 * 2.0 (no discount since distance <= 100)
        assertEquals(270.0, c.calculateTripCost("REGULAR", 150), 0.01); // (150 * 2.0) * 0.9 = 270
        assertEquals(200.0, c.calculateTripCost("GUEST", 100), 0.01);
    }

    @Test public void testClampGaugeReading() {
        assertEquals(10, c.clampGaugeReading(5, 10, 50));
        assertEquals(50, c.clampGaugeReading(60, 10, 50));
        assertEquals(30, c.clampGaugeReading(30, 10, 50));
    }

    @Test public void testCalculateParkingFee() {
        assertEquals(0.0, c.calculateParkingFee(0), 0.01);
        assertEquals(10.0, c.calculateParkingFee(2), 0.01); // 2 * 5
        assertEquals(20.0, c.calculateParkingFee(5), 0.01); // 5 * 4
        assertEquals(30.0, c.calculateParkingFee(10), 0.01); // 10 * 3
    }

    @Test public void testIsValidUserRegistration() {
        assertTrue(c.isValidUserRegistration("Alex99", 25));
        assertFalse(c.isValidUserRegistration("Alex", 25)); // Too short (< 5)
        assertFalse(c.isValidUserRegistration(null, 25)); // Null check
        assertFalse(c.isValidUserRegistration("Alex99", 17)); // Under 18
        assertFalse(c.isValidUserRegistration("Alex99", 101)); // Over 100
    }
}
