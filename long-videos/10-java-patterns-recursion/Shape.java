interface Shape { double area(); }
record Circle(double r) implements Shape {
    public double area() { return 3 * r * r; }
}
record Sq(double s) implements Shape {
    public double area() { return s * s; }
}

double total(List<Shape> shapes) {
    double sum = 0;
    for (Shape s : shapes) sum += s.area();
    return sum;
}

void main() {
    IO.println(total(List.of(
        new Circle(1), new Sq(2))));
}
