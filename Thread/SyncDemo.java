package Thread;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.StampedLock;

class BankAccount1 {
    private int balance = 100;

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " withdrawing " + amount);
            balance -= amount;
            System.out.println("Balance after withdrawal: " + balance);
        } else {
            System.out.println("Insufficient funds for " + Thread.currentThread().getName());
        }
    }
}


class BankAccount2 {
    private int balance = 100;
    private final ReentrantLock lock = new ReentrantLock();

    public void withdraw(int amount) {
        lock.lock();
        try {
            if (balance >= amount) {
                System.out.println(Thread.currentThread().getName() + " withdrawing " + amount);
                balance -= amount;
                System.out.println("Balance after withdrawal: " + balance);
            } else {
                System.out.println("Insufficient funds for " + Thread.currentThread().getName());
            }
        } finally {
            lock.unlock();
        }
    }
}


class BankAccount3 {
    private AtomicInteger balance = new AtomicInteger(100);

    public void withdraw(int amount) {
        int currentBalance;
        do {
            currentBalance = balance.get();
            if (currentBalance < amount) {
                System.out.println("Insufficient funds for " + Thread.currentThread().getName());
                return;
            }
        } while (!balance.compareAndSet(currentBalance, currentBalance - amount));

        System.out.println(Thread.currentThread().getName() + " withdrew " + amount);
        System.out.println("Balance after withdrawal: " + balance.get());
    }
}

class BankAccount4 {
    private int balance = 100;
    private final StampedLock lock = new StampedLock();

    // Exclusive write lock
    public void withdraw(int amount) {
        long stamp = lock.writeLock();
        try {
            if (balance >= amount) {
                System.out.println(Thread.currentThread().getName() + " withdrawing " + amount);
                balance -= amount;
                System.out.println("Balance after withdrawal: " + balance);
            } else {
                System.out.println("Insufficient funds for " + Thread.currentThread().getName());
            }
        } finally {
            lock.unlockWrite(stamp);
        }
    }

    // Optimistic read lock
    public int getBalance() {
        long stamp = lock.tryOptimisticRead();
        int currentBalance = balance;

        // Validate if a write occurred during read
        if (!lock.validate(stamp)) {
            // Fallback to read lock
            stamp = lock.readLock();
            try {
                currentBalance = balance;
            } finally {
                lock.unlockRead(stamp);
            }
        }
        return currentBalance;
    }
}


class BankAccountRW {
    private int balance = 100;
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

    public void withdraw(int amount) {
        rwLock.writeLock().lock();
        try {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + " withdrew " + amount + ", balance: " + balance);
            }
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    public int getBalance() {
        rwLock.readLock().lock();
        try {
            return balance;
        } finally {
            rwLock.readLock().unlock();
        }
    }
}
class Resource {
    private final Semaphore semaphore = new Semaphore(3); // max 3 permits

    public void useResource() {
        try {
            semaphore.acquire();
            System.out.println(Thread.currentThread().getName() + " using resource...");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaphore.release();
        }
    }
}

class Worker extends Thread {
    private CountDownLatch latch;

    Worker(CountDownLatch latch) {
        this.latch = latch;
    }

    public void run() {
        System.out.println(Thread.currentThread().getName() + " finished work");
        latch.countDown(); // decrement latch
    }
}

class Task extends Thread {
    private CyclicBarrier barrier;

    Task(CyclicBarrier barrier) {
        this.barrier = barrier;
    }

    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " reached barrier");
            barrier.await();
            System.out.println(Thread.currentThread().getName() + " proceeding...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
/*5. Phaser
More flexible than CyclicBarrier and CountDownLatch.

Supports multiple phases of synchronization.

Example: Threads can synchronize at multiple checkpoints in a workflow.*/

/*
* 🔹 Summary of Synchronization Tools
Tool	                Best Use Case
synchronized	        Simple critical sections
ReentrantLock	        Advanced locking with fairness, tryLock
Atomic classes	        Lightweight counters, CAS operations
StampedLock	Read-heavy  workloads with optimistic reads
ReentrantReadWriteLock	Many readers, few writers
Semaphore	            Limit concurrent access (e.g., resource pool)
CountDownLatch	        Wait until tasks complete
CyclicBarrier	        Threads wait for each other at checkpoints
Phaser	                Multi-phase synchronization

*
* */
public class SyncDemo {
//    Every type is the different type of synchorization lock
    public static void main(String[] args) throws InterruptedException {
        BankAccount1 account = new BankAccount1();

        Runnable task = () -> account.withdraw(70);

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");

        t1.start();
        t2.start();



        BankAccount2 account2 = new BankAccount2();

        Runnable task1 = () -> account2.withdraw(70);

        Thread t3 = new Thread(task1, "Thread-1");
        Thread t4 = new Thread(task1, "Thread-2");

        t3.start();
        t4.start();


        BankAccount3 account3 = new BankAccount3();

        Runnable task3 = () -> account3.withdraw(70);

        Thread t5 = new Thread(task3, "Thread-1");
        Thread t6 = new Thread(task3, "Thread-2");

        t5.start();
        t6.start();


        BankAccount4 account4 = new BankAccount4();

        Runnable withdrawTask = () -> account4.withdraw(70);
        Runnable readTask = () -> System.out.println(Thread.currentThread().getName() + " balance: " + account4.getBalance());

        Thread t7 = new Thread(withdrawTask, "Thread-1");
        Thread t8 = new Thread(readTask, "Thread-2");
        Thread t9 = new Thread(readTask, "Thread-3");

        t7.start();
        t8.start();
        t9.start();


        CountDownLatch latch = new CountDownLatch(3);
        new Worker(latch).start();
        new Worker(latch).start();
        new Worker(latch).start();

        latch.await(); // wait until all workers finish
        System.out.println("All workers finished. Proceeding...");



        CyclicBarrier barrier = new CyclicBarrier(3, () -> System.out.println("All threads reached barrier!"));
        new Task(barrier).start();
        new Task(barrier).start();
        new Task(barrier).start();

    }
}























