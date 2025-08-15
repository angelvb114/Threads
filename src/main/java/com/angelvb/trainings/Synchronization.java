package com.angelvb.trainings;

import com.angelvb.trainings.model.Connector;
import com.angelvb.trainings.util.GetConnectors;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import static java.lang.Thread.sleep;

/**
 * Class in charge to show how to work the synchronized modifier
 */
@Slf4j
public class Synchronization {

    private static final List<Connector> connectors = GetConnectors.connectors;
    private static Integer counter = 0;

    @AllArgsConstructor
    public static class CommonThread implements Runnable {

        private final String threadName;

        @Override
        public void run() {
            while (!connectors.isEmpty()) {
                /*
                We can use synchronized block to block only the inside code
                The lock can be specified
                We can use synchronized (Synchronization.class) to use de intrinsic lock however
                is better if we use a independent lock like
                'private static final Object lock1 = new Object();'
                and in this case we can use the lock of the connector object
                 */
                synchronized (connectors) {
                    printData(connectors.getFirst(), threadName);
                }
                removeItem();
                try {
                    sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    log.error("Error to sleep thread: {}", e.getMessage());
                }
            }
        }

        /*
        We can use synchronized method to ensure than only one thread enters at a time
        The lock is done on the current object (this)
         */
        private static synchronized void  removeItem() {
            connectors.removeFirst();
        }

        private static void printData(Connector connector, String threadName) {
            log.info("{} {} ==> Connector: {} Translation: {}",
                counter, threadName, connector.getWord(), connector.getTranslation());
            counter++;
        }
    }

    public static void main(String[] args) {
        var threadOne = new Thread(new CommonThread("Thread Print One"));
        var threadTwo = new Thread(new CommonThread("Thread Print Two"));

        threadOne.start();
        threadTwo.start();

        try {
            // Waiting for both threads
            threadOne.join();
            threadTwo.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Error waiting the Treads: {}", e.getMessage());
        }
    }
}
