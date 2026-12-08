void main() {
    List<String> f = Arrays.asList("a", "b");
    f.set(0, "z");
    IO.println(f);
    try {
        f.add("c");
    } catch (UnsupportedOperationException e) {
        IO.println("UnsupportedOperationException");
    }
}
