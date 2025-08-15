package com.angelvb.trainings;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Class in charge to show an example about livelock
 * <p>
 * A livelock is a situation in concurrent programming where two or more threads are actively
 * changing their states in response to each other, but none of them can make progress in their execution.
 * Unlike a deadlock, where threads are stuck waiting for resources held by each other, in a livelock,
 * threads continue to execute but are unable to complete their tasks.
 */
@Slf4j
public class Livelock {

    private final Lock lock1 = new ReentrantLock(true);
    private final Lock lock2 = new ReentrantLock(true);


    private void worker1() {
        while (true) {
            try {
                lock1.tryLock(50, TimeUnit.MILLISECONDS);
                log.info("Worker1 acquires the lock1...");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.info("Worker1 tries to get lock2...");
            if (lock2.tryLock()) {
                log.info("Worker1 acquires the lock2...");
                lock2.unlock();
            } else {
                log.info("Worker1 can not acquire lock2...");
                continue;
            }
            break;
        }
        lock1.unlock();
        lock2.unlock();
    }

    private void worker2() {
        while (true) {
            try {
                lock2.tryLock(50, TimeUnit.MILLISECONDS);
                log.info("Worker2 acquires the lock2...");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.info("Worker2 tries to get lock1...");
            if (lock1.tryLock()) {
                log.info("Worker2 acquires the lock1...");
                lock1.unlock();
            } else {
                log.info("Worker2 can not acquire lock1...");
                continue;
            }
            break;
        }
        lock1.unlock();
        lock2.unlock();
    }

    public static void main(String[] args) {
        Livelock livelock = new Livelock();

        new Thread(livelock::worker1, "worker1").start();
        new Thread(livelock::worker2, "worker2").start();
    }
}
