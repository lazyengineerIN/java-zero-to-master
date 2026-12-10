interface Sender { void send(String m); }
class Email implements Sender {
    public void send(String m) {
        IO.println("Email: " + m);
    }
}
class Sms implements Sender {
    public void send(String m) {
        IO.println("SMS: " + m);
    }
}

class Notifier {
    Sender s;
    Notifier(Sender s) { this.s = s; }
    void hello() { s.send("Hi"); }
}

void main() {
    new Notifier(new Email()).hello();
    new Notifier(new Sms()).hello();
}
