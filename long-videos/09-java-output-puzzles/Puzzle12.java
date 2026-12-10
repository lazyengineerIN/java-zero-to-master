void main() {
    IO.println(1.0 / 0);
    try {
        IO.println(1 / 0);
    } catch (ArithmeticException e) {
        IO.println("ArithmeticException");
    }
}
