package com.angelvb.trainings;

import lombok.extern.slf4j.Slf4j;

import static java.lang.Thread.sleep;

/**
 * Class in charge of show an example about the threads priority
 */
@Slf4j
public class ThreadPriority {
    public static void main(String[] args) {
        Thread maxPriorityThread = new Thread(new Runnable() {
            @Override
            public void run() {
                sleepThread();
                log.warn("This is the max priority to a thread");
            }
        });
        Thread minPriorityThread = new Thread(new Runnable() {
            @Override
            public void run() {
                sleepThread();
                log.warn("This is the min priority to a thread");
            }
        });

        maxPriorityThread.setPriority(Thread.MAX_PRIORITY);
        minPriorityThread.setPriority(Thread.MIN_PRIORITY);

        minPriorityThread.start();
        maxPriorityThread.start();

        log.info("The priority by default and the current thread as well is: {}", Thread.currentThread().getPriority());
        log.info("The max priority is: {}", maxPriorityThread.getPriority());
        log.info("The min priority is: {}", minPriorityThread.getPriority());
    }

    private static void sleepThread() {
        try {
            sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Error to sleep thread: {}", e.getMessage());
        }
    }
}