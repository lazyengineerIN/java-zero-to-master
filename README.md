# Java: Zero to Master

Code from **The Lazy Engineer** videos on YouTube: [@LazyEngineerHQ](https://www.youtube.com/@LazyEngineerHQ).

Learn Java from zero. Every example here appears in a video, and every program was compiled and run on Java 25.

## Run an example

You need [JDK 25](https://jdk.java.net/). Open a folder, then:

```bash
javac Main.java
java Main
```

Use the file's own name if it isn't `Main.java`. Each folder's `expected.txt` shows what the program should print.

## Long videos

| Video | Code | Covers |
|---|---|---|
| Learn Java by Building a Chai Shop App | [ChaiShop.java](long-videos/01-chai-shop/ChaiShop.java) | Topics #1 to #30 |
| Learn Java OOP: Build a Real Order App | [RajuOrders.java](long-videos/02-raju-order-app/RajuOrders.java) | Topics #31 to #54. [Watch](https://youtu.be/HtTApAMzU9o) |
| Learn Java Exceptions and ArrayList in 8 Minutes | [RajuPayments.java](long-videos/03-raju-payment-rescue/RajuPayments.java) | Topics #55 to #60. [Watch](https://youtu.be/Z4YR6RsSS1g) |
| Learn Java Collections in 10 Minutes: HashMap, List and Set | [RajuFestival.java](long-videos/04-raju-festival-rush/RajuFestival.java) | Topics #61 to #70. [Watch](https://youtu.be/5XqG5tDUAgs) |
| Learn Java Lambdas and Streams in 10 Minutes (Modern Java) | [RajuMorning.java](long-videos/05-raju-morning-after/RajuMorning.java) | Topics #71 to #78. [Watch](https://youtu.be/auaFsXVPN94) |
| How Java Memory Works in 10 Minutes: Heap, Stack and GC | [RajuNight.java](long-videos/06-raju-night-shift/RajuNight.java) | Topics #79 to #86. Run: `javac -g RajuNight.java` then `java -XX:+UseG1GC -Xmx64m RajuNight`. [Watch](https://youtu.be/EVKlxj-L9JY) |
| Learn Java Multithreading in 10 Minutes: Threads and Locks | [TicketRush.java](long-videos/07-raju-last-seat/TicketRush.java) | Topics #87 to #96. JDK 25. Run: `javac --release 25 --enable-preview TicketRush.java` then `java --enable-preview TicketRush`. Video coming soon |
| Java JDBC Tutorial: Files, Maven and JUnit in 10 Minutes | [TicketShop.java](long-videos/08-raju-keeps-bookings/TicketShop.java) | Topics #97 to #100. JDK 25. Run: `java -cp h2-2.3.232.jar TicketShop.java`; tests: `bash run.sh`. Video coming soon |
| Java Output Puzzles: 14 Tricky Questions Explained | [09-java-output-puzzles](long-videos/09-java-output-puzzles) | 14 puzzles from Shorts #101 to #122. JDK 25. Run: `java Puzzle1.java`. Video coming soon |
| Java Design Patterns, SOLID and Recursion for Beginners | [10-java-patterns-recursion](long-videos/10-java-patterns-recursion) | Topics from Shorts #104 to #117. JDK 25. Run: `java Singleton.java`. Video coming soon |

## Shorts

| # | Topic | Video |
|---|---|---|
| 3 | [What Happens When You Run Java Code?](shorts/003-from-java-to-your-cpu) | [Watch](https://youtube.com/shorts/WF7tkqWih7k) |
| 4 | [Hello World in Java Explained (Why 5 Lines?)](shorts/004-hello-world-line-by-line) | [Watch](https://youtube.com/shorts/TTianTdMNdA) |
| 5 | [public static void main Explained (+ Java 25)](shorts/005-why-public-static-void-main) | [Watch](https://youtube.com/shorts/Dak3dcFIzeM) |
| 6 | [Java Variables Explained With Boxes](shorts/006-variables-are-boxes) | [Watch](https://youtube.com/shorts/eFc6_goiHtY) |
| 7 | [All 8 Java Primitive Types in 40 Seconds](shorts/007-the-8-primitive-types) | [Watch](https://youtube.com/shorts/pJ9zKIVDcJA) |
| 8 | [Java Integer Overflow (Why MAX + 1 Is Negative)](shorts/008-integer-overflow) | [Watch](https://youtube.com/shorts/ikbxJHlhGC8) |
| 9 | [Why 'A' + 1 = 66 in Java](shorts/009-char-is-a-number) | [Watch](https://youtube.com/shorts/CkG-1EiUzS0) |
| 10 | [Type Casting in Java (Why 9.99 Becomes 9)](shorts/010-type-casting) | [Watch](https://youtube.com/shorts/-3kY3StI5BM) |
| 11 | [The % Operator in Java Isn't Percent](shorts/011-arithmetic-and) | [Watch](https://youtube.com/shorts/FrxOjViJX3Q) |
| 12 | [Why 5 / 2 = 2 in Java](shorts/012-why-5-2-2-in-java) | [Watch](https://youtube.com/shorts/gx0lkGs5RUw) |
| 13 | [i++ vs ++i in Java (The Difference)](shorts/013-i-vs-i) | [Watch](https://youtube.com/shorts/DGJqHyP0OIU) |
| 14 | [What a String Really Is in Java](shorts/014-strings-basics) | [Watch](https://youtube.com/shorts/RR61hZsCyJI) |
| 15 | [Why You Can Never Change a Java String](shorts/015-strings-never-change) | [Watch](https://youtube.com/shorts/-mO2c4z9eBQ) |
| 16 | [The Java String Pool Explained](shorts/016-the-string-pool) | Soon |
| 17 | [== vs .equals() in Java (#1 Beginner Bug)](shorts/017-vs-equals) | Soon |
| 18 | [Read User Input in Java with Scanner](shorts/018-reading-user-input) | Soon |
| 19 | [Java if / else if / else Explained](shorts/019-if-and-else) | Soon |
| 20 | [Java switch and Ternary Operator](shorts/020-switch-and-ternary) | Soon |
| 21 | [Your Phone Charger Is a While Loop](shorts/021-the-while-loop) | Soon |
| 22 | [The Java for Loop Explained With Push-Ups](shorts/022-the-for-loop) | Soon |
| 23 | [Why the ATM Always Shows the Menu (do-while)](shorts/023-do-while) | Soon |
| 24 | [break vs continue in Java (Playlist Example)](shorts/024-break-continue) | Soon |
| 25 | [Nested Loops = Times Tables](shorts/025-nested-loops) | Soon |
| 26 | [Why Do Arrays Start at 0?](shorts/026-arrays) | Soon |
| 27 | [ArrayIndexOutOfBoundsException Explained](shorts/027-out-of-bounds) | Soon |
| 28 | [Java 2D Arrays = Cinema Seats](shorts/028-2d-arrays) | Soon |
| 29 | [Java for-each Loop (No Index Needed)](shorts/029-for-each) | [Watch](https://youtube.com/shorts/g3IIG6xkN48) |
| 30 | [Stop Sorting Arrays by Hand: Java Arrays Class](shorts/030-the-arrays-toolbox) | [Watch](https://youtube.com/shorts/xoZVx4ysKss) |
| 31 | [Java Methods Explained (Write Once, Call Anywhere)](shorts/031-methods) | [Watch](https://youtube.com/shorts/-xCl7vY-t5g) |
| 32 | [Pass by Value in Java: Why It Didn't Change](shorts/032-pass-by-value) | [Watch](https://youtube.com/shorts/91T_GkMSvzQ) |
| 33 | [Java Call Stack Explained (Stack of Plates)](shorts/033-the-call-stack) | [Watch](https://youtube.com/shorts/QHfBWWJEeyU) |
| 34 | [Recursion in Java Explained (Factorial Example)](shorts/034-recursion) | [Watch](https://youtube.com/shorts/EzbGzz9-nNg) |
| 35 | [Method Overloading in Java (Same Name, No Error?)](shorts/035-overloading) | [Watch](https://youtube.com/shorts/W6WQK7WXWuU) |
| 36 | [Cannot Find Symbol in Java? Variable Scope Explained](shorts/036-scope) | [Watch](https://youtube.com/shorts/Fw-z5s9kkCE) |
| 37 | [Stack vs Heap in Java Explained (Pocket vs Locker)](shorts/037-stack-vs-heap) | [Watch](https://youtube.com/shorts/COP4j96qbbQ) |
| 38 | [NullPointerException in Java: Why It Happens + Fix](shorts/038-null) | [Watch](https://youtube.com/shorts/bFiYtqs54JA) |
| 39 | [Class vs Object in Java (Blueprint vs Car)](shorts/039-class-vs-object) | [Watch](https://youtube.com/shorts/EcoRNmzfq5o) |
| 40 | [Java Constructor Explained (How Objects Are Born)](shorts/040-constructors) | [Watch](https://youtube.com/shorts/13eY3NMYbwQ) |
| 41 | [this Keyword in Java Explained (Which name?)](shorts/041-this) | [Watch](https://youtube.com/shorts/Kk95ho4WqLI) |
| 42 | [static Keyword in Java Explained (One Shared Copy)](shorts/042-static) | [Watch](https://youtube.com/shorts/5rW1OWuRklA) |
| 43 | [Encapsulation in Java (Why Fields Are private)](shorts/043-encapsulation) | [Watch](https://youtube.com/shorts/4tkNN5UQhTs) |
| 44 | [Inheritance in Java Explained (Stop Copy-Pasting)](shorts/044-inheritance) | Soon |
| 45 | [super Keyword in Java (Who Gets Built First?)](shorts/045-super) | Soon |
| 46 | [Polymorphism in Java (Same Call, Different Result)](shorts/046-polymorphism) | Soon |
| 47 | [Overloading vs Overriding in Java (Interview Fav)](shorts/047-overloading-vs-overriding) | Soon |
| 48 | [Abstract Class in Java Explained (Can't Create It)](shorts/048-abstract-classes) | Soon |
| 49 | [Interface in Java Explained (A Contract)](shorts/049-interfaces) | Soon |
| 50 | [final Keyword in Java (3 Meanings, 1 Word)](shorts/050-final) | Soon |
| 51 | [Object Class in Java (Every Class's Secret Parent)](shorts/051-object-class) | Soon |
| 52 | [Java Records Explained (A Whole Class in 1 Line)](shorts/052-records) | Soon |
| 53 | [Enum in Java Explained (Stop Using Magic Strings)](shorts/053-enums) | Soon |
| 54 | [What Is an Exception in Java? (Divide by Zero)](shorts/054-exceptions) | Soon |
| 55 | [try catch finally in Java Explained (Don't Crash)](shorts/055-try-catch-finally) | Soon |
| 56 | [Checked vs Unchecked Exceptions in Java](shorts/056-checked-vs-unchecked) | Soon |
| 57 | [throw vs throws in Java (Make Your Own Exception)](shorts/057-throw-vs-throws) | Soon |
| 58 | [try-with-resources in Java (Auto Close)](shorts/058-try-with-resources) | Soon |
| 59 | [Why Use Collections in Java? (Arrays Can't Grow)](shorts/059-why-collections) | Soon |
| 60 | [How ArrayList Grows in Java (What Happens When Full)](shorts/060-arraylist-growth) | Soon |

Stay lazy. Stay curious.
