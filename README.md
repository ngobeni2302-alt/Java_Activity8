# 🚦 Activity 8: Conditionals Masterclass (15 Problems)

Welcome to **Activity 8**! This activity is designed to take you from core conditional logic to advanced control flow patterns in Java. You will tackle **15 real-world logistics, safety, and validation problems** divided into three distinct difficulty tiers.

---

## 🎯 Conceptual Knowledge Map

Before jumping into the problems, keep these key Java rules in mind:

| Concept | Syntax Example | When to Use / Rule |
| :--- | :--- | :--- |
| **Relational Operators** | `>`, `<`, `>=`, `<=`, `==`, `!=` | Comparing primitive numbers (`int`, `double`, `boolean`). |
| **Logical AND** | `conditionA && conditionB` | Returns `true` **only if both** sides are true. |
| **Logical OR** | `conditionA \|\| conditionB` | Returns `true` **if at least one** side is true. |
| **String Comparison** | `str1.equals(str2)` | **ALWAYS** use `.equals()` for text strings! Never use `==` to compare String contents. |
| **Null Safety Guard** | `str != null && str.length() >= 5` | Place null checks **first** so Java short-circuits before throwing a `NullPointerException`. |
| **Ternary Operator** | `condition ? valueIfTrue : valueIfFalse` | Clean shorthand for simple `if/else` assignments. |

---

## 📚 Problem Breakdown by Tier

### 🟢 Tier 1: Easy Problems (1 – 5)
Focus on fundamental boolean evaluations, relational operators (`>`, `<`, `>=`, `<=`), and binary decision trees (`if` / `else`).
1. **`isEligibleToDrive(int age)`**: Evaluate minimum age requirements ($\ge 21$).
2. **`isFreezing(int temperatureCelsius)`**: Identify freezing threshold temperatures ($\le 0$).
3. **`checkSpeeding(int currentSpeed)`**: Return speed warning messages based on limit bounds.
4. **`evaluateInspectionScore(int score)`**: Perform pass/fail classification against a pass grade ($\ge 60$).
5. **`isFuelLow(int fuelLiters)`**: Monitor fuel level flags ($< 10$).

---

### 🟡 Tier 2: Medium Problems (6 – 10)
Focus on multi-way branch chains (`if` / `else if` / `else`), range checking using logical operators (`&&`, `||`), and String method execution.
6. **`getCargoTier(double weightKg)`**: Classify cargo into weight tiers (`Light`, `Medium`, `Heavy`).
7. **`isValidAisle(int aisleNumber, boolean isAisleActive)`**: Check range boundaries ($1 \le \text{aisle} \le 50$) combined with boolean status flags.
8. **`getAccessCode(String vehicleType)`**: Map text input (`"Truck"`, `"Van"`, `"Sedan"`) to access integers using `.equals()`.
9. **`qualifiesForTollDiscount(boolean isElectric, boolean isOffPeakHours)`**: Apply logical `||` to determine discount eligibility.
10. **`classifySpeedPerformance(int speed, int target)`**: Compare measured speeds directly against dynamic target numbers.

---

### 🔴 Tier 3: Hard Problems (11 – 15)
Focus on complex logical expressions, multi-variable calculations, range boundary clamping, tiered pricing logic, and null-safe input validation.
11. **`canDispatchShipment(...)`**: Evaluate complex nested boolean logic containing grouping parentheses `(A && B && (C || D))`.
12. **`calculateTripCost(String customerTier, double distance)`**: Calculate base costs and apply conditional percentage discounts based on membership tier and trip distance.
13. **`clampGaugeReading(int value, int minLimit, int maxLimit)`**: Restrict an out-of-bounds number within a strict `min` and `max` safety envelope.
14. **`calculateParkingFee(int hours)`**: Calculate total parking charges using tiered hourly pricing structures.
15. **`isValidUserRegistration(String username, int age)`**: Implement safe multi-condition validation that handles `null` references cleanly.

---

## 🛠️ How to Run & Verify Your Solutions

1. Open your terminal inside the `activity8` project folder.
2. Run the automated Maven test runner:
   ```bash
   mvn test