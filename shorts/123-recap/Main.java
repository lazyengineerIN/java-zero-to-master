void main() {
    List<String> tasks = new ArrayList<>(List.of("chai", "code", "sleep"));
    tasks.add("repeat");
    for (String t : tasks) IO.println(t);
    IO.println(tasks.stream().filter(t -> t.length() > 4).count());
}
