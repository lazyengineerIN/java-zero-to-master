interface Flyer { String fly(); }
class Bird { }
class Sparrow extends Bird implements Flyer {
    public String fly() { return "flies"; }
}
class Penguin extends Bird { }

void main() {
    Sparrow s = new Sparrow();
    IO.println(s.fly());
    Bird p = new Penguin();
    IO.println(p instanceof Flyer);
}
