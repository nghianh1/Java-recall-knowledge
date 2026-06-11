package com.example.learningjavaspringboot.practice;

import java.util.List;
import java.util.Optional;

/**
 * EXERCISE 06 — Exception Handling: throw/catch, checked vs unchecked,
 *               try-with-resources, custom exceptions, and Optional-vs-throw.
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Exercise06_Exceptions.main()'".
 *   (Plain Java with a main method — it does NOT start Spring.)
 *
 * THE BIG IDEA — SEPARATE THE HAPPY PATH FROM THE THINGS THAT GO WRONG:
 *   Normal code reads top-to-bottom (the "happy path"). When something the code
 *   can't handle locally happens, you THROW an exception — execution jumps out of
 *   the current method, unwinding until some enclosing try/catch handles it.
 *
 *   Java has TWO families of exceptions, and the difference drives the whole design:
 *
 *     UNCHECKED (extends RuntimeException) — "the caller made a programming
 *       mistake." NullPointerException, IllegalArgumentException, etc. The compiler
 *       does NOT force you to catch them. You used one in Ex02: a negative deposit
 *       throws IllegalArgumentException, because passing -5 is just a bug.
 *
 *     CHECKED (extends Exception, but NOT RuntimeException) — "a foreseeable
 *       condition the caller should plan for." The compiler FORCES the caller to
 *       either catch it or declare `throws`. Below, an overdraft is modeled this
 *       way: running out of money is a real business outcome, not a typo.
 *
 *   And TRY-WITH-RESOURCES guarantees cleanup: anything you open in
 *   `try (Resource r = ...) { ... }` has its close() called automatically when the
 *   block ends — whether it finished normally OR an exception flew out. No leaks.
 *
 * YOUR TASKS (each marked // TODO below):
 *   1. withdraw(...)   throw the custom checked exception on an overdraft.
 *   2. findAccount(...) return an Optional — absence is normal data, not an error.
 *   3. (main) write your OWN try-with-resources + catch for Bob's overdraft.
 *   4. (main) use findAccount and handle BOTH the found and not-found cases.
 *   5. Answer the "think" question in a comment.
 *
 * The custom exception class and the AuditLog resource are WORKED FOR YOU as
 * models — read them first. Run it, then tell me you're done and I'll review.
 */
public class Exercise06_Exceptions {

    public static void main(String[] args) {
        BankAccount2 alice = new BankAccount2("Alice", 100.0);
        BankAccount2 bob   = new BankAccount2("Bob", 0.0);
        List<BankAccount2> accounts = List.of(alice, bob);

        // ================= WORKED MODEL — read this carefully =================
        // try-with-resources: AuditLog is opened here. Its close() is GUARANTEED
        // to run when this block exits — even though we throw partway through.
        try (AuditLog log = new AuditLog("alice-session")) {
            log.record("withdraw 30 from Alice");
            alice.withdraw(30.0);                 // fine -> balance 70.0

            log.record("withdraw 1000 from Alice");
            alice.withdraw(1_000.0);              // THROWS InsufficientFundsException

            System.out.println("(this line is skipped)");
        } catch (InsufficientFundsException e) {
            // We CHOSE to make this checked, so the compiler made us handle it.
            System.out.println("Handled overdraft: " + e.getMessage());
        }
        // <-- AuditLog.close() already printed by the time we get here.
        System.out.println("Alice ended at balance " + alice.getBalance());
        System.out.println();

        // ============================ YOUR TURN ============================

        // TODO 3: do the SAME shape for Bob, who has 0.0. Inside a
        //   try (AuditLog log = new AuditLog("bob-session")) { ... }
        //   block, call bob.withdraw(10.0) (which will overdraw), and catch the
        //   InsufficientFundsException to print a friendly message. Confirm the
        //   "closing audit log" line still prints even though it threw.
        try(AuditLog log = new AuditLog("bob-session")) {
            log.record("withdraw 10 from bob");
            alice.withdraw(10.0);                 // THROWS InsufficientFundsException
        } catch (InsufficientFundsException e) {
            System.out.println("Handled overdraft: " + e.getMessage());
        }


        // TODO 4: call findAccount(accounts, "Alice") and findAccount(accounts, "Carol").
        //   "Alice" is present; "Carol" is not. Handle BOTH without crashing —
        //   e.g. with Optional.ifPresentOrElse, or .map(...).orElse(...):
        //       findAccount(accounts, "Carol")
        //           .ifPresentOrElse(
        //               acc -> System.out.println("Found: " + acc),
        //               ()  -> System.out.println("No account for Carol"));
        findAccount(accounts,"Alice").ifPresentOrElse(acc-> System.out.println("Found: "+ acc),()-> System.out.println("No account found for Alice"));
        findAccount(accounts,"Carol").ifPresentOrElse(acc-> System.out.println("Found: "+ acc),()-> System.out.println("No account found for Carol"));;


        // TODO 5 (think, no code needed): deposit() throws IllegalArgumentException
        //   (UNchecked) for a negative amount, but withdraw() throws
        //   InsufficientFundsException (CHECKED) for an overdraft. Why does that
        //   split make sense — what's different about the two situations? And when
        //   would you rather RETURN an Optional (like findAccount) than THROW?
        //   Jot your answer here.
        //I don't know, please explain it for me

    }

    /**
     * TODO 2 — look up an account by owner name.
     *
     * "Not found" is a NORMAL, expected outcome of a search — not an error — so we
     * return an Optional instead of throwing. (Contrast with withdraw, where an
     * overdraft really is an exceptional condition.)
     *
     * Implement with a stream (cleanest):
     *   return accounts.stream()
     *           .filter(a -> a.getOwner().equals(owner))
     *           .findFirst();              // already returns Optional<BankAccount>
     * ...or a plain for-each loop returning Optional.of(a) / Optional.empty().
     */
    static Optional<BankAccount2> findAccount(List<BankAccount2> accounts, String owner) {
        // TODO 2: replace the stub below.
        return accounts.stream().filter(bankAccount -> bankAccount.getOwner().equals(owner)).findFirst(); // <-- replace
    }
}

/**
 * WORKED MODEL — a CUSTOM CHECKED exception.
 *
 * Extending `Exception` (not `RuntimeException`) makes it CHECKED: callers of any
 * method that `throws` it must handle or re-declare it. The only required piece is
 * a constructor that passes a human-readable message up to the parent via super().
 */
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);   // stored, and returned later by e.getMessage()
    }
}

/**
 * WORKED MODEL — a resource for try-with-resources.
 *
 * Implementing AutoCloseable means an object can be declared in a
 * `try (...)` header, and Java calls close() automatically when the block ends —
 * success or failure. Real resources are files, sockets, DB connections; here we
 * just print so you can SEE exactly when open and close happen.
 */
class AuditLog implements AutoCloseable {

    private final String name;

    public AuditLog(String name) {
        this.name = name;
        System.out.println("[" + name + "] opened audit log");
    }

    public void record(String entry) {
        System.out.println("[" + name + "] " + entry);
    }

    @Override
    public void close() {
        // Runs automatically at the end of the try-with-resources block.
        System.out.println("[" + name + "] closing audit log");
    }
}

/**
 * A trimmed-down BankAccount (your Ex02 friend). The constructor and deposit()
 * are given; withdraw() is your TODO 1.
 */
class BankAccount2 {

    private final String owner;
    private double balance;

    public BankAccount2(String owner, double initialBalance) {
        // Note the order: null FIRST, so isBlank() can never run on a null
        // (the Ex02 lesson). These are UNCHECKED — bad arguments are caller bugs.
        if (owner == null || owner.isBlank())
            throw new IllegalArgumentException("owner required");
        if (initialBalance < 0)
            throw new IllegalArgumentException("balance can't be negative");
        this.owner = owner;
        this.balance = initialBalance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    /** Negative amount = a programming bug -> UNCHECKED exception. */
    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("deposit must be positive");
        balance += amount;
    }

    /**
     * TODO 1 — withdraw money, refusing to overdraw.
     *
     * The signature already declares `throws InsufficientFundsException` (the
     * CHECKED exception), which is why main() is forced to catch it.
     *
     * Implement:
     *   - if amount <= 0, throw new IllegalArgumentException("withdrawal must be positive")
     *     (a caller bug -> unchecked, like deposit).
     *   - if amount > balance, throw new InsufficientFundsException(
     *         "cannot withdraw " + amount + " from balance " + balance)
     *     (a real business condition -> the checked exception).
     *   - otherwise subtract amount from balance.
     */
    public void withdraw(double amount) throws InsufficientFundsException {

        if(amount<=0) throw new IllegalArgumentException("withdrawal must be positive");

        if(amount>balance) throw new InsufficientFundsException("cannot withdraw "+amount+" from balance" +balance);

        balance -= amount;
    }
}
