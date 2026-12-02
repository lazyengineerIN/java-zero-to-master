class Bill {
    // ticket 900, plus one booking fee of 50
    static int total(int seats) {
        if (seats < 1) throw new IllegalArgumentException("no seats");
        return seats * 900 + 50;
    }
}
