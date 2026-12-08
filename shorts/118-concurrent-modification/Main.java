void main() {
    List<Integer> n = new ArrayList<>(List.of(1, 2, 3, 4));
    try {
        for (Integer x : n)
            if (x == 2) n.remove(x);
    } catch (ConcurrentModificationException e) {
        IO.println("ConcurrentModificationException");
    }
    n.removeIf(x -> x == 2);
    IO.println(n);
}
