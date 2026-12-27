# Hospital Management System

## Testing Documentation

### 1. Create patient and doctor objects

- **Input:** Create three Patient objects and three Doctor objects.
- **Expected Result:** Each object receives a unique ID, including across different subclasses.
- **Actual Result:** All six objects received unique IDs. Patients were assigned IDs from 1 to 3, while doctors received IDs from 4 to 6.
- **Status:** Passed

### 2. Invalid name, age or salary

**Test: Invalid age**

- **Input:** Create a Doctor object with age -15.
- **Expected Result:** The invalid age is rejected, and the constructor assigns a safe default value (0). The application continues running.
- **Actual Result:** The Doctor object was created successfully with ID 6, the specified name, specialization and salary. Its age was set to 0. An invalid age message was displayed in the console, and the main menu remained accessible.
- **Status:** Passed

**Additional checks:**

Invalid names and salaries were also tested. The program displayed the corresponding validation messages, rejected invalid values, and continued running normally.

- **Status:** Passed

### 3. Charge 2000 to balance 5000

- **Input:** Initial balance: 5000. Call addCharge(2000).
- **Expected Result:** Balance becomes 7000.
- **Actual Result:** The balance successfully increased to 7000.
- **Status:** Passed

### 4. Pay 3000 from balance 7000

- **Input:** Initial balance: 7000. Call payBill(3000).
- **Expected Result:** Balance becomes 4000.
- **Actual Result:** The balance successfully decreased to 4000.
- **Status:** Passed

### 5. Pay 5000 from balance 4000

- **Input:** Initial balance: 4000. Attempt to pay 5000 using payBill(5000).
- **Expected Result:** The payment is rejected because the requested amount exceeds the outstanding balance. The balance remains unchanged.
- **Actual Result:** The payment was rejected. The console displayed: `"Payment failed. Invalid amount or insufficient balance."` The navigation menu opened again, and the patient's balance remained 4000.
- **Status:** Passed

### 6. Zero, negative or nonfinite amount

- **Input:**
    - Enter Double.NaN when prompted for a payment amount.
    - Enter -100 as a payment amount.
    - Enter 0 as a payment amount.

- **Expected Result:** Invalid amounts are rejected, the patient's balance remains unchanged, and the application continues running.

- **Actual Result:**
    - Double.NaN: The input was rejected, and the program displayed "Invalid amount. Please enter a number."
    - -100: The payment was rejected, and the program displayed "Payment failed. Invalid amount or insufficient balance."
    - 0: The payment was rejected with the same error message.
    - The navigation menu remained accessible.

- **Status:** Passed

### 7. Update a doctor specialization

- **Input:** Change an existing doctor's specialization.
- **Expected Result:** All appointments associated with that doctor display the updated specialization.
- **Actual Result:** The updated specialization was reflected in the appointment information, confirming that appointments retain references to the existing Doctor objects.
- **Status:** Passed

### 8. Display department / appointment

- **Input:** Display all departments and appointments.
- **Expected Result:** Each department displays its assigned doctors, while each appointment displays the correct patient, doctor and appointment details.
- **Actual Result:** All three departments displayed their corresponding doctors correctly. All three appointments displayed the correct patient and doctor information, including diagnosis, outstanding balance, date, time and room.
- **Status:** Passed

### 9. Unknown ID or invalid menu input

- **Input:** Enter 25 as a menu option.
- **Expected Result:** An error message is displayed, and the main menu appears again.
- **Actual Result:** The program displayed "Invalid menu option. Please enter a number from 0 to 8." and reopened the navigation menu.
- **Status:** Passed

### 10. Select Exit

- **Input:** Enter 0 in the main menu.
- **Expected Result:** The application terminates normally.
- **Actual Result:** The program displayed "Exiting Hospital System..." and terminated with exit code 0.
- **Status:** Passed