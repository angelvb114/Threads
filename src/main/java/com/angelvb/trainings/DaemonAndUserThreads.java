package com.angelvb.trainings;

import lombok.extern.slf4j.Slf4j;

import static java.lang.Thread.sleep;

/**
 * Class in charge to show an example about Daemon and User Threads
 */
@Slf4j
public class DaemonAndUserThreads {

    public static void main(String[] args) {

        Thread userThread = new Thread(() -> {
            for (var i = 0; i < 6; i++) {
                sleepThread(2000);
                log.info("This is a user thread");
            }
        });
        Thread daemonThread = new Thread(() -> {
            while (true) {
                sleepThread(1000);
                log.info("This is a daemon thread");
            }
        });

        // We are creating a daemon thread that will be running in background
        daemonThread.setDaemon(true);

        // When the user thread will finish the daemon thread will finish as well
        userThread.start();
        daemonThread.start();


    }

    private static void sleepThread(int millis) {
        try {
            sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Error to sleep thread: {}", e.getMessage());
        }
    }
}
