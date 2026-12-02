#!/usr/bin/env bash
# Run every demo of Long 08 and print the real output. Needs JDK 25.
set -u
cd "$(dirname "$0")"
LIB="${LIB:-lib}"  # folder with h2-2.3.232.jar and junit-platform-console-standalone-1.11.4.jar (from Maven Central)
H2="$LIB/h2-2.3.232.jar"
JUNIT="$LIB/junit-platform-console-standalone-1.11.4.jar"
rm -rf out && mkdir -p out/buggy out/fixed

echo "### with the H2 jar"
java -cp "$H2" TicketShop.java

echo "### without the H2 jar"
java TicketShop.java 2>&1 | grep -E 'SQLException|^=='

for v in buggy fixed; do
  echo "### tests: $v"
  javac --release 25 -Xlint:all -cp "$JUNIT" -d "out/$v" "$v/Bill.java" BillTest.java
  java -jar "$JUNIT" execute --class-path "out/$v" --select-class BillTest \
    --details=tree --disable-ansi-colors --disable-banner 2>&1 |
    grep -E 'oneSeat|twoSeats|zeroSeats|expected:|tests successful|tests failed'
done
rm -rf out
