void main() {
    Integer x = null;
    try {
        int y = x;
    } catch (NullPointerException e) {
        IO.println("NullPointerException");
    }
}
