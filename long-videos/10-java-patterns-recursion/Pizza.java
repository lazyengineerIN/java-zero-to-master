static class Pizza {
    String size, top;
    boolean cheese;
    static class Builder {
        Pizza p = new Pizza();
        Builder size(String s) {
            p.size = s; return this;
        }
        Builder cheese(boolean c) {
            p.cheese = c; return this;
        }
        Builder top(String t) {
            p.top = t; return this;
        }
        Pizza build() { return p; }
    }
    public String toString() {
        return size + " " + (cheese ? "cheese " : "")
            + top;
    }
}

void main() {
    var p = new Pizza.Builder()
        .size("large").cheese(true)
        .top("corn").build();
    IO.println(p);
}
