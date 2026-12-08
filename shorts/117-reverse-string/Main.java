String rev(String s) {
    if (s.isEmpty()) return "";
    return rev(s.substring(1)) + s.charAt(0);
}

void main() {
    IO.println(rev("java"));
}
