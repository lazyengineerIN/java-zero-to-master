int fib(int n) {
    if (n <= 1) return n;
    return fib(n - 1) + fib(n - 2);
}

void main() {
    IO.println(fib(6));
    IO.println(fib(10));
}
