package com.angelvb.trainings;

import com.angelvb.trainings.model.Connector;
import com.angelvb.trainings.util.GetConnectors;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import static java.lang.Thread.sleep;

/**
 * Class in charge to show an example about volatile word
 * <p>
 * Ensures that any thread reading the variable gets the most recent value written by another thread.
 */
@Getter
@Setter
@Slf4j
class PrintedThread implements Runnable {
    private volatile boolean terminate; //The variable don't save in the cache thread memory instead of save in main (RAM memory)
    private List<Connector> connectors = GetConnectors.connectors;

    @Override
    public void run() {
        while (!isTerminate()) {
            printData(connectors.getFirst());
            connectors.removeFirst();
            try {
                sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.error("Error to sleep thread: {}", e.getMessage());
            }
        }
    }

    private static void printData(Connector connector) {
        log.info("Connector: {} Translation: {}",
            connector.getWord(), connector.getTranslation());
    }
}

@Slf4j
public class Volatile {
    public static void main(String[] args) {
        PrintedThread printedThread = new PrintedThread();
        new Thread(printedThread).start();
        try {
            sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Error to sleep thread: {}", e.getMessage());
        }
        printedThread.setTerminate(true);
    }
}
