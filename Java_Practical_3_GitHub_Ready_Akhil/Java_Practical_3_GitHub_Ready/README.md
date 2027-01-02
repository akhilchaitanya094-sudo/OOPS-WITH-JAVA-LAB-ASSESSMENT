# Java Practical 3 — BankAccount Encapsulation

## Aim
Develop a `BankAccount` class with private fields and accessors/mutators that maintain a non-negative balance. Test that the invariant cannot be broken through the public interface.

## Files
- `src/BankAccount.java` — encapsulated bank account class.
- `src/BankAccountTest.java` — driver program with valid and invalid operation tests.
- `screenshots/recreated_output_preview.png` — recreated console-output preview for D. Harijeeth; run the program locally to capture original terminal evidence.
- `college_logo.*` — college header/logo artwork reused from the previous practical record.

## Compile and run
From the project root:

```powershell
javac -d out src/BankAccount.java src/BankAccountTest.java
java -cp out BankAccountTest
```

## Concepts
- `private` fields hide the internal state from direct outside access.
- Getters provide controlled access to values.
- The setter, constructor, deposit and withdrawal methods validate input.
- The invariant is `balance >= 0`.

## Test cases
1. Valid initial balance of 5000.
2. Deposit 1000; expected balance 6000.
3. Withdraw 2000; expected balance 4000.
4. Attempt to set a negative balance; rejected.
5. Attempt to withdraw more than the balance; rejected.
6. Attempt a negative deposit; rejected.

## Observed result
The supplied execution screenshot shows a final balance of 4000.0 and the message `TEST PASSED: Balance invariant maintained.`

## Student Details
- Student: D. Harijeeth
- Roll Number: 25MVCSMR0641

## GitHub
https://github.com/akkuradamanoj944-sketch/Java-Lab-practical.git
