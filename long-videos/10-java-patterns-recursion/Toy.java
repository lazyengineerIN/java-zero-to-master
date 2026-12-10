interface Toy { String name(); }
record Car() implements Toy {
    public String name() { return "Car"; }
}
record Doll() implements Toy {
    public String name() { return "Doll"; }
}

class Factory {
    static Toy make(String n) {
        return switch (n) {
            case "car" -> new Car();
            case "doll" -> new Doll();
            default -> throw
                new IllegalArgumentException(n);
        };
    }
}

void main() {
    Toy a = Factory.make("car");
    Toy b = Factory.make("doll");
    IO.println(a.name() + " " + b.name());
}
