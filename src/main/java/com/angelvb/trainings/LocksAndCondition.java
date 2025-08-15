package com.angelvb.trainings;

import com.angelvb.trainings.model.Connector;
import com.angelvb.trainings.util.GetConnectors;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Class in charge to show how to use lock instead of synchronized blocks
 * <p>
 * Feature                       | synchronized                                                            | Lock (e.g., ReentrantLock)
 * ------------------------ | --------------------------------------------------------- | -----------------------------------------------
 * Simplicity                   | Easy to use and understand.                                     | More complex, requires manual management.
 * Automatic Locking     | Automatically acquires and releases the lock.           | Requires manual lock release.
 * Change Visibility        | Guarantees visibility of changes between threads.   | Does not guarantee visibility; requires explicit management.
 * Flexibility                  | Less flexible; does not allow trying to acquire lock. | Very flexible; allows tryLock(), conditions, etc.
 * Interruption             | Cannot be interrupted.                                             | Allows interruption of threads waiting for a lock.
 * Performance             | May be less efficient under high contention.           | Better performance in high contention situations.
 * Risk of Deadlocks     | Lower risk due to its simplicity.                              | Higher risk if not managed correctly.
 */
@Slf4j
public class LocksAndCondition {

    private static Integer counter = 0;
    private final Lock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();
    private static final List<Connector> connectors = GetConnectors.connectors;

    public void printFirstPart() {
        while (!connectors.isEmpty()) {
            lock.lock(); // Block the process
            printData(connectors.getFirst());
            connectors.removeFirst();
            if (connectors.size() == 9) {
                try {
                    condition.await(); // We create a condition to await the thread (It's similar to wait())
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    log.error("Error to await thread: {}", e.getMessage());
                } finally {
                    lock.unlock(); // We unlock the process
                }
            }
        }
    }

    public void printSecondPart() {
        while (!connectors.isEmpty()) {
            lock.lock();
            printData(connectors.getFirst());
            connectors.removeFirst();
            condition.signal(); // We create a condition to signal the thread (It's similar to notify())
            lock.unlock(); // We unlock the process
        }
    }

    public static void main(String[] args) {
        WaitAndNotify waitAndNotify = new WaitAndNotify();
        new Thread(waitAndNotify::printFirstPart).start();
        new Thread(waitAndNotify::printSecondPart).start();
    }

    private static void printData(Connector connector) {
        log.info("{} ==> Connector: {} Translation: {}",
            counter, connector.getWord(), connector.getTranslation());
        counter++;
    }
}
