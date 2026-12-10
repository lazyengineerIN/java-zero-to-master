static class Bell {
    private static final Bell ONE = new Bell();
    private Bell() {}
    static Bell get() { return ONE; }
}

void main() {
    IO.println(Bell.get() == Bell.get());
}
