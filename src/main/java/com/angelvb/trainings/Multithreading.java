package com.angelvb.trainings;

import com.angelvb.trainings.model.Connector;
import com.angelvb.trainings.util.GetConnectors;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * Class in charge to show an example of how to create threads and how to run them
 */
@Slf4j
public class Multithreading {

    private static final List<Connector> connectors = GetConnectors.connectors;

    // This class create a Thread implements the Runnable interface
    @AllArgsConstructor
    static class PrintThreadWithRunnable implements Runnable{

        private final String threadName;

        @Override
        public void run() {
            connectors.forEach(connector -> printData(connector, threadName));
        }

    }

    // This class create a thread extends to the ThreadClass
    @AllArgsConstructor
    static class PrintThreadWithThread extends Thread{

        private final String threadName;

        @Override
        public void run() {
            connectors.forEach(connector -> printData(connector, threadName));
        }
    }

    private static void printData(Connector connector, String threadName) {
        log.info("Thread {} ==> Connector: {} Translation: {}",
            threadName, connector.getWord(), connector.getTranslation());
    }

    public static void main(String[] args) {
        Thread threadPrintOne = new Thread(new PrintThreadWithRunnable("Thread Print One"));
        Thread threadPrintTwo = new PrintThreadWithThread("Thread Print Two");

        threadPrintOne.start();
        threadPrintTwo.start();

        try {
            // Waiting for both threads
            threadPrintOne.join();
            threadPrintTwo.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Error waiting the Treads: {}", e.getMessage());
        }
    }
}
