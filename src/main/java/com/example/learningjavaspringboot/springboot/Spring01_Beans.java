package com.example.learningjavaspringboot.springboot;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * SPRING 01 — Beans, Inversion of Control (IoC) & Dependency Injection (DI).
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Spring01_Beans.main()'".
 *   This does NOT need a database, Docker, or a web server — it spins up a tiny
 *   Spring container by hand so you can watch the one idea that everything else in
 *   Spring is built on. (Later exercises will boot the real app.)
 *
 * THE BIG IDEA — YOU STOP CALLING `new`; THE CONTAINER WIRES YOUR OBJECTS:
 *
 *   In plain Java you build your own object graph:
 *       var clock   = new ClockProvider();
 *       var greeter = new GreetingService(clock);   // YOU pass the dependency
 *   Every class has to know how to construct its collaborators. That coupling
 *   spreads everywhere and makes things hard to swap out or test.
 *
 *   Spring flips this around — INVERSION OF CONTROL. You describe your objects and
 *   their dependencies, and a CONTAINER (the "ApplicationContext") creates them,
 *   figures out who needs whom, and hands each one its collaborators. Giving an
 *   object its dependencies instead of letting it build its own is DEPENDENCY
 *   INJECTION. You just ask the container for a finished, fully-wired object.
 *
 *   The pieces, by example:
 *
 *     @Component / @Service       // "container, please manage an instance of this
 *     class Foo { ... }           //  class." A managed instance is called a BEAN.
 *                                 //  @Service/@Repository/@Controller are just
 *                                 //  @Component with a role label (same mechanics).
 *
 *     class Bar {
 *         private final Foo foo;          // a dependency — declared, never `new`-ed
 *         Bar(Foo foo) { this.foo = foo; }// CONSTRUCTOR INJECTION: the container
 *     }                                   //  sees Bar needs a Foo and passes one in
 *
 *     context.getBean(Bar.class)  // ask the container for Bar — it returns a Bar
 *                                 //  whose `foo` is already filled in.
 *
 *   Why CONSTRUCTOR injection + `private final`:
 *     - the object is fully built and valid the instant it exists (no half-wired state);
 *     - `final` means the dependency can't be swapped out later — immutable, safe;
 *     - dependencies are OBVIOUS — they're right there in the constructor signature;
 *     - in a test you can just `new Bar(fakeFoo)` — no Spring needed.
 *
 *   SINGLETON by default: the container makes exactly ONE instance of each bean and
 *   shares it everywhere it's needed. You'll prove this yourself in TODO 3.
 *
 *   The link to the real app: @SpringBootApplication (on LearningJavaSpringBootApplication)
 *   does exactly what main() below does — it builds an ApplicationContext and SCANS your
 *   packages for @Component/@Service/etc. to register as beans, automatically. Here we
 *   register them by hand so the magic isn't hidden.
 *
 * YOUR TASKS (each marked // TODO below):
 *   1. AuditLog          — declare a simple @Component bean that stores messages.
 *   2. NotificationService — a @Service that gets AuditLog via CONSTRUCTOR injection
 *                            (mirror the worked GreetingService).
 *   3. In main(), pull your beans from the container and prove the singleton idea.
 *   4. Answer the "think" question in a comment.
 *
 * ClockProvider + GreetingService are WORKED FOR YOU — read them first, run the file,
 * then build your parallel pair. Tell me you're done and I'll review what you wrote.
 */
public class Spring01_Beans {

    public static void main(String[] args) {
        // The container. We hand it the bean CLASSES; it instantiates each one and
        // wires constructor dependencies for us. (The real app discovers these by
        // scanning packages instead of listing them — same result.)
        var context = new AnnotationConfigApplicationContext(
                ClockProvider.class,
                GreetingService.class,
                AuditLog.class,             // <-- you build this (TODO 1)
                NotificationService.class   // <-- you build this (TODO 2)
        );

        // ===== WORKED: ask the container for a bean — it's already fully wired =====
        // Notice we never wrote `new GreetingService(new ClockProvider())`. We just
        // asked for a GreetingService and got one with its ClockProvider injected.
        GreetingService greeter = context.getBean(GreetingService.class);
        System.out.println(greeter.greet("Ada"));     // -> Good morning Ada, it's 09:00
        System.out.println(greeter.greet("Linus"));   // -> Good morning Linus, it's 09:00
        System.out.println();

        // ===== YOUR TURN (TODO 3) — uncomment these AFTER finishing TODO 1 & 2 =====
        // NotificationService notifications = context.getBean(NotificationService.class);
        // notifications.send("ada", "deploy finished");
        // notifications.send("linus", "build is green");
        //
        // // Pull the AuditLog out SEPARATELY. Key insight: this is the SAME object the
        // // NotificationService just wrote to — the container created exactly ONE
        // // AuditLog (a singleton) and shared it. So the entries are already here:
        // AuditLog auditLog = context.getBean(AuditLog.class);
        // System.out.println("Audit entries: " + auditLog.entries());
        // // expect: [ada: deploy finished, linus: build is green]

        context.close();
    }

    // TODO 4 (think, no code needed): jot your answers here.
    //   (a) We never call `new GreetingService(...)`. What does letting the container
    //       build it buy us over `new`-ing it ourselves?
    //   (b) The fields are `private final`. Why is constructor injection (vs. setting
    //       a field later) a good fit for a `final` dependency?
}

/**
 * WORKED MODEL — a no-dependency @Component.
 *
 * @Component tells the container "manage an instance of me." This bean has no
 * collaborators of its own; it just provides a value. (Fixed string so the output
 * is predictable for this exercise.)
 */
@Component
class ClockProvider {

    String currentTime() {
        return "09:00";
    }
}

/**
 * WORKED MODEL — a @Service that DEPENDS ON another bean, via constructor injection.
 *
 * GreetingService needs a ClockProvider. It does NOT create one. It declares the
 * dependency as a `private final` field and accepts it in the constructor — the
 * container sees the constructor needs a ClockProvider and supplies the managed one.
 */
@Service
class GreetingService {

    private final ClockProvider clock;          // declared, never `new`-ed

    GreetingService(ClockProvider clock) {      // <-- constructor injection
        this.clock = clock;
    }

    String greet(String name) {
        return "Good morning " + name + ", it's " + clock.currentTime();
    }
}

/**
 * TODO 1 — build AuditLog, a simple @Component bean that remembers messages.
 *
 *   1a. Annotate the class with @Component (so the container manages it).
 *       (The field is given to you — a list to accumulate messages in.)
 *   1b. Add:  void record(String message)   — appends `message` to `entries`.
 *   1c. Add:  List<String> entries()         — returns the recorded messages.
 *             (Return a defensive copy: `return List.copyOf(entries);` so callers
 *              can't mutate your internal list. We learned this instinct in the
 *              fundamentals track.)
 *
 * No dependencies here — this is the plainest kind of bean. NotificationService
 * (TODO 2) will depend on it.
 */
class AuditLog {

    private final List<String> entries = new ArrayList<>();

    // TODO 1: add @Component above the class, then implement record(...) and entries().
}

/**
 * TODO 2 — build NotificationService, a @Service that uses AuditLog.
 *
 * Mirror GreetingService exactly, but depend on AuditLog instead of ClockProvider:
 *   2a. Annotate the class with @Service.
 *   2b. Add a `private final AuditLog auditLog;` field.
 *   2c. Add a constructor `NotificationService(AuditLog auditLog)` that assigns it
 *       (this is the constructor injection — the container passes in the one AuditLog).
 *   2d. Add:  void send(String user, String text)
 *             which records the line  user + ": " + text  into the audit log,
 *             e.g. send("ada", "deploy finished") records "ada: deploy finished".
 *
 * The class is empty so the file still compiles. Add the members above, then go
 * back to main() and uncomment the TODO 3 block to try it.
 */
class NotificationService {
    // TODO 2: implement as described above (look at GreetingService for the shape).
}
