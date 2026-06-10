package com.example.learningjavaspringboot.practice;

/**
 * EXERCISE 02 — Object-Oriented Programming: classes, encapsulation, behavior.
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Exercise02_Classes.main()'".
 *   (Plain Java with a main method — it does NOT start Spring.)
 *
 * THE BIG IDEA — ENCAPSULATION:
 *   A class bundles DATA (fields) with the BEHAVIOR that is allowed to change
 *   that data (methods). We make the fields `private` so NO outside code can
 *   reach in and set them directly. The only way to change the balance is to
 *   call deposit(...) or withdraw(...) — and those methods enforce the rules
 *   (you can't deposit a negative amount; you can't overdraw the account).
 *
 *   This is the whole point of OOP: the object protects its own invariants.
 *   "Invariant" = a rule that must ALWAYS be true (here: balance >= 0).
 *
 * YOUR TASKS (each marked // TODO below):
 *   1. Finish the constructor: validate the inputs, then assign the fields.
 *   2. Write the getBalance() getter (getOwner() is done for you as a model).
 *   3. Implement deposit(double amount).
 *   4. Implement withdraw(double amount) so it refuses to overdraw.
 *   5. Implement toString() so printing an account reads nicely.
 *   6. Fill in the TODOs inside main() to exercise your class.
 *
 * Run it, then tell me you're done and I'll review what you wrote.
 */
public class Exercise02_Classes {

    public static void main(String[] args) {
        // Create an account for "Alice" starting with 100.0
        BankAccount alice = new BankAccount("Alice", 100.0);

        System.out.println(alice);              // uses your toString()
        alice.deposit(50.0);                    // balance -> 150.0
        alice.withdraw(30.0);                   // balance -> 120.0
        alice.withdraw(1_000.0);                // should be REFUSED (overdraft)

        // TODO 6a: print alice again to confirm the balance is 120.0.
        System.out.println(alice.toString());
        // TODO 6b: create a SECOND account for "Bob" with 0.0,
        //          try to withdraw 10 from it (should be refused),
        //          deposit 200, then print Bob.
        BankAccount bob = new BankAccount("Bob", 0.0);
        bob.withdraw(10);
        bob.deposit(200);
        System.out.println(bob.toString());
        // TODO 6c (think, no code needed): why can't we just write
        //          `alice.balance = 999;` here? Try typing it and read the
        //          compiler error. Jot your answer in a comment.
        //we can't write alice.balance = 999 because balance it encapsulate in BankAccount Class so that it violate encapsulation principle
    }
}

/**
 * A simple bank account. Fields are PRIVATE so the balance can only change
 * through deposit/withdraw, which enforce the rules.
 *
 * (Defined in the same file for convenience. In real code each public class
 * lives in its own file named after the class.)
 */
class BankAccount {

    // --- FIELDS (state) ---
    // `private` = only code INSIDE this class can touch these directly.
    // `final`   = owner is set once in the constructor and can never change.

    private final String owner;
    private double balance;

    // --- CONSTRUCTOR ---
    // Runs once when you write `new BankAccount(...)`. Its job is to put the
    // object into a VALID starting state.
    public BankAccount(String owner, double initialBalance) {
        // TODO 1: guard against bad input BEFORE assigning, e.g.:
        //   - if owner is null or blank, throw new IllegalArgumentException("owner required")
        //   - if initialBalance is negative, throw new IllegalArgumentException("balance can't be negative")
        // Then assign the parameters to the fields. Because the parameter is
        // also named `owner`, use `this.owner = owner;` so Java knows which is
        // the field and which is the parameter. ("this" = the current object.)
        if(owner.isBlank() || owner==null) throw new IllegalArgumentException("owner required");

        if(initialBalance<0) throw new IllegalArgumentException("balance can't be negative");

        this.balance=initialBalance;
        this.owner=owner;
    }

    // --- GETTERS (read-only access to private state) ---

    // Worked example — copy this pattern for getBalance().
    public String getOwner() {
        return owner;
    }


    public double getBalance() {
        // TODO 2: return the balance field.
        return balance; // <-- replace
    }

    // --- BEHAVIOR (the only ways to change the balance) ---

    public void deposit(double amount) {
        // TODO 3:
        //   - if amount <= 0, reject it (throw IllegalArgumentException OR just
        //     print a message and return — your choice for now).
        //   - otherwise add amount to balance.
        if(amount<0) throw new IllegalArgumentException("amount can't be negative");

        this.balance +=amount;
    }

    public void withdraw(double amount) {
        // TODO 4:
        //   - if amount <= 0, reject it.
        //   - if amount > balance, REFUSE the overdraft: print something like
        //       "Refused: insufficient funds" and return WITHOUT changing balance.
        //   - otherwise subtract amount from balance.
        if(amount<=0) return;

        if(amount>this.balance){ System.out.println("Refused: insufficient funds"); return;}

        this.balance-=amount;
    }

    // --- toString: how this object describes itself when printed ---
    @Override
    public String toString() {
        // TODO 5: return a String like  "BankAccount[owner=Alice, balance=120.0]"
        return "BankAccount[owner="+this.owner+", balance="+this.balance+"]"; // <-- replace
    }
}
