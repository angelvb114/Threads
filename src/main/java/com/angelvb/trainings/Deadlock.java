package com.angelvb.trainings;

import com.angelvb.trainings.model.Connector;
import com.angelvb.trainings.util.GetConnectors;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static java.lang.Thread.sleep;

/**
 * Class in charge of show an example about deadlock scenario
 * <p>
 * A deadlock occurs when two or more threads block each other, waiting for resources
 * that the other threads hold, leading to an indefinite waiting state.
 * <p>
 * Prevention and Resolution of Deadlocks
 * Avoid Hold and Wait: Ensure threads do not hold resources while waiting for others.
 * Resource Acquisition Order: Establish a global order for acquiring resources to prevent circular waits.
 * Timeouts: Implement timeouts when trying to acquire resources to detect and resolve deadlocks.
 * Deadlock Detection: Use tools or algorithms to detect deadlocks at runtime and take corrective actions.
 */
@Slf4j
public class Deadlock {

    protected Integer counter = 0;
    private final Lock lock1 = new ReentrantLock();
    private final Lock lock2 = new ReentrantLock();
    private static final List<Connector> connectors = GetConnectors.connectors;

    public void printOddsWords() {
        lock1.lock(); // Block the process
        if (counter % 2 != 0) {
            printData(connectors.getFirst());
            connectors.removeFirst();
        }
        sleepThread();
        lock2.lock(); // Block the second process
        log.info("Doing something with lock 2");
        // The two process will be unlocked
        lock1.unlock();
        lock2.unlock();
    }

    public void printPairsWords() {
        lock2.lock(); // Block the process
        if (counter % 2 == 0) {
            printData(connectors.getFirst());
            connectors.removeFirst();
        }
        sleepThread();
        lock1.lock(); // Block the first process
        log.info("Doing something with lock 1");
        // The two process will be unlocked
        lock2.unlock();
        lock1.unlock();
    }

    public static void main(String[] args) {
        var deadlock = new Deadlock();
        var oddsThread = new Thread(deadlock::printOddsWords);
        var pairsThread = new Thread(deadlock::printPairsWords);
        while (!connectors.isEmpty()){
            oddsThread.start();
            pairsThread.start();
        }

    }

    private void printData(Connector connector) {
        log.info("{} ==> Connector: {} Translation: {}",
            counter, connector.getWord(), connector.getTranslation());
        counter++;
    }

    private static void sleepThread() {
        try {
            sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Error to sleep thread: {}", e.getMessage());
        }
    }
}
