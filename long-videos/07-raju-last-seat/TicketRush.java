import java.lang.management.ManagementFactory;

// ---- 1. Threads
void send(String name) {
    pause(300);
    IO.println(name + " ticket sent");
}

// ---- 2. Race condition
int sold = 0;
int seats = 1;
CyclicBarrier bothChecked = new CyclicBarrier(2);

void book() {
    if (seats > 0) {
        meet(bothChecked);          // force the bad timing
        seats--;
    }
}

// ---- 3. synchronized
int safeSeats = 1;

synchronized boolean safeBook() {
    if (safeSeats == 0) return false;
    safeSeats--;
    return true;
}

// ---- 4. volatile
boolean closed = false;
volatile boolean shopClosed = false;

// ---- 5. Deadlock
final Object seatLock = new Object();
final Object payLock = new Object();

void grab(Object first, Object second, CyclicBarrier bothHold) {
    synchronized (first) {
        meet(bothHold);
        synchronized (second) {
            IO.println("never printed");
        }
    }
}

// helpers
void pause(long ms) {
    try { Thread.sleep(ms); }
    catch (InterruptedException e) { throw new RuntimeException(e); }
}

void meet(CyclicBarrier barrier) {
    try { barrier.await(); }
    catch (Exception e) { throw new RuntimeException(e); }
}

void both(Runnable job) throws InterruptedException {
    var a = new Thread(job);
    var b = new Thread(job);
    a.start();
    b.start();
    a.join();
    b.join();
}

void main() throws Exception {
    IO.println("== 1 threads");
    var asha = new Thread(() -> send("Asha"));
    asha.run();                                   // no new thread
    var ravi = new Thread(() -> IO.println("on " + Thread.currentThread().getName()), "mailer");
    ravi.run();
    var kiran = new Thread(() -> IO.println("on " + Thread.currentThread().getName()), "mailer");
    kiran.start();
    kiran.join();

    IO.println("== 2 race");
    Runnable count = () -> {
        for (int i = 0; i < 100_000; i++) sold++;
    };
    both(count);
    IO.println("Lost sales: " + (sold < 200_000));
    both(this::book);
    IO.println("Seats left: " + seats);

    IO.println("== 3 synchronized");
    var winners = new AtomicInteger();
    both(() -> {
        if (safeBook()) winners.incrementAndGet();
    });
    IO.println("Winners: " + winners.get() + ", seats left: " + safeSeats);
    var clicks = new AtomicInteger();
    both(() -> {
        for (int i = 0; i < 100_000; i++) clicks.incrementAndGet();
    });
    IO.println("Atomic count: " + clicks.get());

    IO.println("== 4 volatile");
    var deaf = new Thread(() -> {
        while (!closed) { }
    });
    deaf.setDaemon(true);
    deaf.start();
    pause(200);
    closed = true;
    deaf.join(1000);
    IO.println("Plain flag, still running: " + deaf.isAlive());
    var good = new Thread(() -> {
        while (!shopClosed) { }
    });
    good.start();
    pause(200);
    shopClosed = true;
    good.join(1000);
    IO.println("Volatile flag, still running: " + good.isAlive());

    IO.println("== 5 deadlock");
    var bothHold = new CyclicBarrier(2);
    var buyer = new Thread(() -> grab(seatLock, payLock, bothHold), "buyer");
    var refund = new Thread(() -> grab(payLock, seatLock, bothHold), "refund");
    buyer.setDaemon(true);
    refund.setDaemon(true);
    buyer.start();
    refund.start();
    buyer.join(500);
    var stuck = ManagementFactory.getThreadMXBean().findDeadlockedThreads();
    IO.println("Deadlocked threads: " + stuck.length);

    IO.println("== 6 executor");
    var workers = ConcurrentHashMap.<String>newKeySet();
    try (var pool = Executors.newFixedThreadPool(4)) {
        for (int i = 0; i < 1000; i++)
            pool.submit(() -> workers.add(Thread.currentThread().getName()));
    }
    IO.println("Tasks: 1000, threads used: " + workers.size());
    try (var pool = Executors.newFixedThreadPool(2)) {
        Future<Integer> bad = pool.submit(() -> 100 / 0);
        pause(100);
        IO.println("No error yet...");
        try { bad.get(); }
        catch (ExecutionException e) {
            IO.println("get() threw: " + e.getCause().getMessage());
        }
    }

    IO.println("== 7 completable future");
    long start = System.nanoTime();
    var price = CompletableFuture.supplyAsync(() -> { pause(500); return 900; });
    var fee = CompletableFuture.supplyAsync(() -> { pause(500); return 50; });
    var total = price.thenCombine(fee, Integer::sum);
    IO.println("Total: " + total.join());
    IO.println("Under 900 ms: " + ((System.nanoTime() - start) / 1_000_000 < 900));
    var coupon = CompletableFuture
        .supplyAsync(() -> Integer.parseInt("FREE"))
        .exceptionally(e -> 0);
    IO.println("Discount: " + coupon.join());

    IO.println("== 8 concurrent map");
    var tally = new ConcurrentHashMap<String, Integer>();
    both(() -> {
        for (int i = 0; i < 100_000; i++)
            tally.put("vip", tally.getOrDefault("vip", 0) + 1);
    });
    IO.println("get + put lost sales: " + (tally.get("vip") < 200_000));
    tally.clear();
    both(() -> {
        for (int i = 0; i < 100_000; i++)
            tally.merge("vip", 1, Integer::sum);
    });
    IO.println("merge: " + tally.get("vip"));

    IO.println("== 9 virtual threads");
    var served = new AtomicInteger();
    long began = System.nanoTime();
    try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
        for (int i = 0; i < 10_000; i++)
            pool.submit(() -> {
                pause(1000);               // pretend: waiting on a bank
                served.incrementAndGet();
            });
    }
    long seconds = (System.nanoTime() - began) / 1_000_000_000;
    IO.println("Served: " + served.get() + ", under 3 s: " + (seconds < 3));

    IO.println("== 10 structured concurrency (preview)");
    StructuredTaskScope.Subtask<String> seat = null;
    try (var scope = StructuredTaskScope.open()) {
        seat = scope.fork(() -> { Thread.sleep(5000); return "A12"; });
        scope.fork(() -> { throw new IllegalStateException("card declined"); });
        scope.join();
    } catch (StructuredTaskScope.FailedException e) {
        IO.println("Failed: " + e.getCause().getMessage());
    }
    IO.println("Seat task: " + seat.state());

    IO.println("== homework");
    final String part = "ch";
    IO.println((part + "ai") == "chai");
}
