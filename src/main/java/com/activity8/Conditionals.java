package com.activity8;

public class Conditionals {

    // ==========================================
    // 🟢 EASY PROBLEMS (1 - 5)
    // ==========================================

    // Problem 1: Check if a driver is eligible for a commercial license (age 21 or older)
    public boolean isEligibleToDrive(int age) {
        // TODO: Return true if age is greater than or equal to 21, otherwise false
        if (age >= 21){
            return true;
        }
        return false;
    }

    // Problem 2: Identify if a storage temperature is freezing (0 or below)
    public boolean isFreezing(int temperatureCelsius) {
        // TODO: Return true if temperatureCelsius is less than or equal to 0
        if (temperatureCelsius <= 0){
            return true;
        }
        return false;
    }

    // Problem 3: Detect if speed exceeds a fixed safety limit of 120 km/h
    public String checkSpeeding(int currentSpeed) {
        // TODO: Return "Speeding Warning" if currentSpeed > 120, otherwise return "Normal Speed"
        if (currentSpeed > 120){
            return "Speeding Warning";
        }
        return "Normal Speed";
    }

    // Problem 4: Evaluate pass/fail mark for an inspection score (60 threshold)
    public String evaluateInspectionScore(int score) {
        // TODO: Return "Passed" if score is 60 or higher, otherwise return "Failed"
        if (score >= 60){
            return "Passed";
        }
        return "Failed";
    }

    // Problem 5: Flag if a vehicle fuel level is critically low (less than 10 liters)
    public boolean isFuelLow(int fuelLiters) {
        // TODO: Return true if fuelLiters is strictly less than 10
        if (fuelLiters < 10){
            return true;
        }
        return false;
    }


    // ==========================================
    // 🟡 MEDIUM PROBLEMS (6 - 10)
    // ==========================================

    // Problem 6: Categorize cargo weight into shipping tiers
    // Weight < 100: "Light", 100 to 500: "Medium", > 500: "Heavy"
    public String getCargoTier(double weightKg) {
        // TODO: Use an if / else-if / else chain to return the correct tier string
        if (weightKg < 100){
            return "Light";
        }else if (weightKg >= 100 && weightKg <= 500){
            return "Medium";
        } else {
            return "Heavy";
        }
    }

    // Problem 7: Check if a warehouse slot is active and within acceptable aisle range (1 to 50)
    public boolean isValidAisle(int aisleNumber, boolean isAisleActive) {
        // TODO: Return true ONLY IF isAisleActive is true AND aisleNumber is between 1 and 50 inclusive
        if (isAisleActive && aisleNumber >= 1 && aisleNumber <= 50){
            return true;
        }
        return false;
    }

    // Problem 8: Convert vehicle type string into an access code ("Truck"->1, "Van"->2, "Sedan"->3, others->0)
    public int getAccessCode(String vehicleType) {
        // TODO: Compare vehicleType using .equals(). Return 1 for "Truck", 2 for "Van", 3 for "Sedan", and 0 for anything else.
        if (vehicleType.equals("Truck")){
            return 1;
        } else if (vehicleType.equals("Van")) {
            return 2;
        } else if (vehicleType.equals("Sedan")) {
            return 3;
        } else {
            return 0;
        }
    }

    // Problem 9: Determine if a vehicle qualifies for a toll discount
    // Qualifies if it is an electric vehicle OR traveling during off-peak hours
    public boolean qualifiesForTollDiscount(boolean isElectric, boolean isOffPeakHours) {
        // TODO: Return true if either condition is true
        if (isElectric || isOffPeakHours){
            return true;
        }
        return false;
    }

    // Problem 10: Classify speed performance relative to target
    public String classifySpeedPerformance(int speed, int target) {
        // TODO: Return "Below Target" if speed < target, "On Target" if speed == target, "Above Target" if speed > target
        if (speed < target){
            return "Below Target";
        } else if (speed == target) {
            return "On Target";
        }else {
            return "Above Target";
        }
    }


    // ==========================================
    // 🔴 HARD PROBLEMS (11 - 15)
    // ==========================================

    // Problem 11: Validate dispatch authorization
    // Dispatch is valid if: supervisorApproved is true AND driverLicenseValid is true AND (cargoWeight <= 10000 OR hazardPermitIsPresent is true)
    public boolean canDispatchShipment(boolean supervisorApproved, boolean driverLicenseValid, double cargoWeight, boolean hazardPermitIsPresent) {
        // TODO: Combine logical conditions to evaluate dispatch validity
        if (supervisorApproved && driverLicenseValid && (cargoWeight <= 10000 || hazardPermitIsPresent)){
            return true;
        }
        return false;
    }

    // Problem 12: Calculate discounted trip cost based on customer tier and distance
    // Base cost: distance * 2.0
    // Tier "VIP": 20% discount (multiply cost by 0.8)
    // Tier "REGULAR": 10% discount if distance > 100 (multiply cost by 0.9), otherwise no discount
    // Any other tier: No discount
    public double calculateTripCost(String customerTier, double distance) {
        // TODO: Calculate and return final cost
       double baseCost = distance * 2.0;
       if (customerTier.equals("VIP")){
           return baseCost * 0.8;
       } else if (customerTier.equals("REGULAR")) {
           return baseCost * 0.9;
       } else {
           return baseCost;
       }
    }

    // Problem 13: Clamp a gauge reading within safe min/max limits
    public int clampGaugeReading(int value, int minLimit, int maxLimit) {
        // TODO: If value < minLimit return minLimit. If value > maxLimit return maxLimit. Otherwise return value.
        if (value < minLimit){
            return minLimit;
        } else if (value > maxLimit) {
            return maxLimit;
        } else {
            return value;
        }
    }

    // Problem 14: Determine dynamic parking fee rate per hour
    // Hours 1 to 2: $5 per hour
    // Hours 3 to 8: $4 per hour
    // Hours > 8: $3 per hour
    // If hours <= 0: return 0.0 (Invalid input)
    public double calculateParkingFee(int hours) {
        // TODO: Calculate total fee based on tiered hourly logic
        if (hours <= 0) {
            return 0.0;
        } else if (hours <= 2) {
            return hours * 5.0;
        } else if (hours <= 8) {
            return hours * 4.0;
        } else {
            return hours * 3.0;
        }
    }

    // Problem 15: Validate a complete user registration entry
    // Valid if username is not null AND username length >= 5 AND age >= 18 AND age <= 100
    public boolean isValidUserRegistration(String username, int age) {
        // TODO: Return true if all criteria are satisfied, safely handling null username
        if (username != null && username.length() >= 5 && age >= 18 && age <= 100){
            return true;
        }
        return false;
    }
}
