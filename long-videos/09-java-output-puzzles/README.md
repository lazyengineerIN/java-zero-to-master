# Long 09: Java Output Puzzles (14 puzzles)

Each file is one puzzle from the video. Run it with JDK 25 (compact source files):

    java Puzzle1.java

| File | Puzzle | Prints |
|---|---|---|
| Puzzle1.java | 0.1 + 0.2 | 0.30000000000000004 then false |
| Puzzle2.java | Math.round(2.5) and (-2.5) | 3 then -2 |
| Puzzle3.java | Integer 127 and 128 with == | true then false |
| Puzzle4.java | 'a' + 'b' | 195 then ab |
| Puzzle5.java | 1 + 2 + "3" | 33 then 123 |
| Puzzle6.java | char plus one | A, 66, B |
| Puzzle7.java | toUpperCase | hello then HELLO |
| Puzzle8.java | list.remove(1) | [10, 30, 1] |
| Puzzle9.java | Arrays.asList | [z, b] then UnsupportedOperationException |
| Puzzle10.java | remove in for-each | ConcurrentModificationException then [1, 3, 4] |
| Puzzle11.java | switch fall-through | Tue, Wed |
| Puzzle12.java | divide by zero | Infinity then ArithmeticException |
| Puzzle13.java | null Integer to int | NullPointerException |
| Puzzle14.java | finally after return | finally runs, then 1 |

Extras.java holds the fixes shown in the video (Integer.valueOf, NaN, BigDecimal, new ArrayList) and the homework answer.
