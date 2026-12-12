public class Main {
    static class Parent {
        String name = "Parent";
    }
    static class Child extends Parent {
        String name = "Child";
        void show() {
            System.out.println(this.name);
            System.out.println(super.name);
        }
    }
    public static void main(String[] args) {
        new Child().show();
    }
}
