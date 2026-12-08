int f() {
    try {
        return 1;
    } finally {
        IO.println("finally runs");
    }
}

void main() {
    IO.println(f());
}
