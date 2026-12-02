import java.sql.*;

Path file = Path.of("bookings.txt");

void main() throws Exception {
    files();
    database();
}

// ---- 1 to 3. Files
void files() throws IOException {
    IO.println("== write");
    Files.writeString(file, "Asha,1\n");
    IO.println(Files.exists(file));

    IO.println("== overwrite");
    Files.writeString(file, "Ravi,2\n");
    IO.println(Files.readAllLines(file));

    IO.println("== append");
    Files.writeString(file, "Kiran,3\n", StandardOpenOption.APPEND);
    List<String> lines = Files.readAllLines(file);
    IO.println(lines);

    IO.println("== split");
    int seats = 0;
    for (String line : lines) {
        String[] parts = line.split(",");
        seats += Integer.parseInt(parts[1]);
    }
    IO.println("Seats booked: " + seats);

    IO.println("== missing");
    try {
        Files.readAllLines(Path.of("refunds.txt"));
    } catch (NoSuchFileException e) {
        IO.println("No file: " + e.getFile());
    }
    Files.delete(file);
}

// ---- 8 to 10. Database
void database() throws SQLException {
    String url = "jdbc:h2:mem:night";
    try (Connection db = DriverManager.getConnection(url);
         Statement sql = db.createStatement()) {

        IO.println("== create");
        sql.execute("CREATE TABLE booking(name VARCHAR(40), seats INT)");

        IO.println("== insert");
        var add = db.prepareStatement("INSERT INTO booking VALUES (?, ?)");
        add.setString(1, "Asha");
        add.setInt(2, 1);
        IO.println("Rows added: " + add.executeUpdate());
        add.setString(1, "Ravi");
        add.setInt(2, 2);
        add.executeUpdate();

        IO.println("== select");
        var rows = sql.executeQuery("SELECT name, seats FROM booking ORDER BY name");
        while (rows.next()) {
            IO.println(rows.getString("name") + " " + rows.getInt("seats"));
        }

        IO.println("== injection");
        String typed = "x' OR '1'='1";
        var bad = sql.executeQuery(
            "SELECT name FROM booking WHERE name = '" + typed + "'");
        IO.println("Glued string found: " + count(bad));

        IO.println("== prepared");
        var find = db.prepareStatement("SELECT name FROM booking WHERE name = ?");
        find.setString(1, typed);
        IO.println("Prepared found: " + count(find.executeQuery()));

        IO.println("== rollback");
        sql.execute("CREATE TABLE show_seats(free INT)");
        sql.execute("INSERT INTO show_seats VALUES (1)");
        db.setAutoCommit(false);
        try {
            sql.executeUpdate("UPDATE show_seats SET free = free - 1");
            IO.println("Held, free: " + free(sql));
            pay(false);
            db.commit();
        } catch (IllegalStateException e) {
            db.rollback();
            IO.println("Payment failed: " + e.getMessage());
        }
        IO.println("After rollback, free: " + free(sql));

        IO.println("== commit");
        sql.executeUpdate("UPDATE show_seats SET free = free - 1");
        pay(true);
        db.commit();
        IO.println("After commit, free: " + free(sql));
    }
}

void pay(boolean ok) {
    if (!ok) throw new IllegalStateException("card declined");
}

int count(ResultSet rows) throws SQLException {
    int n = 0;
    while (rows.next()) n++;
    return n;
}

int free(Statement sql) throws SQLException {
    try (ResultSet row = sql.executeQuery("SELECT free FROM show_seats")) {
        row.next();
        return row.getInt("free");
    }
}
