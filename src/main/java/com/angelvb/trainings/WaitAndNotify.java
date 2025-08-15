package com.angelvb.trainings;

import com.angelvb.trainings.model.Connector;
import com.angelvb.trainings.util.GetConnectors;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * This class is in charge to show how to use wait and notify to communicate two different process
 */
@Slf4j
public class WaitAndNotify {

    private static Integer counter = 0;
    private static final List<Connector> connectors = GetConnectors.connectors;

    public void printFirstPart() {
        while (!connectors.isEmpty()) {
            synchronized (this) { // We can use the lock that correspond to the connectors object
                printData(connectors.getFirst());
                connectors.removeFirst();
                if (connectors.size() == 9) {
                    try {
                        wait(); // With this word we can leave waiting the process
                        // We can use connectors.wait()
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        log.error("Error to wait thread: {}", e.getMessage());
                    }
                }
            }
        }
    }

    public void printSecondPart() {
        while (!connectors.isEmpty()) {
            synchronized (this) {
                printData(connectors.getFirst());
                connectors.removeFirst();
                notify(); // With this word we can notify to retake the process
                // We can use connectors.notify()
            }
        }
    }

    /*
     The difference between sleep and wait. They may seem to be very similar but there are fundamental differences between them.
      you call wait on the Object while on the other hand you call sleep on the Thread itself
      wait can be interrupter (this is why we need the InterruptedException) while on the other hand sleep can not
      wait (and notify) must happen in a synchronized  block on the monitor object whereas sleep does not
      sleep operation does not release the locks it holds while on the other hand wait releases the lock on the object that wait() is called on
     */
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
