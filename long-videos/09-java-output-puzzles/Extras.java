void main() {
    List<Integer> l = new ArrayList<>(List.of(10, 20, 30, 1));
    l.remove(Integer.valueOf(1)); IO.println(l);
    IO.println(0.0 / 0);
    IO.println(Math.round(-3.5) + " " + Math.round(2.4) + " " + Math.round(-2.6));
    IO.println((int) 'a' + " " + (int) 'b');
    Integer a = 1000, b = 1000; IO.println(a.equals(b));
    IO.println(new java.math.BigDecimal("0.1").add(new java.math.BigDecimal("0.2")));
    List<String> g = new ArrayList<>(Arrays.asList("a", "b")); g.add("c"); IO.println(g);
    IO.println('a' + 'b' + "c");
}
