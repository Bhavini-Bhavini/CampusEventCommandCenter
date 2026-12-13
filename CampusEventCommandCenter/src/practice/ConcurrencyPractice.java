package practice;

public class ConcurrencyPractice {

    private static int counter = 0;
    private static final Object lock = new Object();

    public static void runDemo() {
        System.out.println("\n===== MULTITHREADING PRACTICE =====");
        System.out.println("Multiprogramming: multiple programs share CPU time.");
        System.out.println("Multithreading: multiple threads run within one process.");
        System.out.println("Concurrency: tasks make progress in overlapping time.");
        System.out.println("Parallelism: tasks execute at the same time on multiple cores.");
        threadAndRunnableDemo();
        threadControlDemo();
        synchronizationDemo();
        producerConsumerDemo();
    }

    private static void threadAndRunnableDemo() {
        System.out.println("\n--- THREAD AND RUNNABLE ---");

        Thread first = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Runnable thread is running.");
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Runnable thread interrupted.");
                }
            }
        });

        System.out.println("State before start: " + first.getState());
        first.start();
        System.out.println("State after start: " + first.getState());

        try {
            first.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("State after completion: " + first.getState());
        System.out.println("Main thread continues after join().");
    }

    private static void threadControlDemo() {
        System.out.println("\\n--- THREAD CONTROL ---");

        Thread directRun = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("run() called directly: " +
                        Thread.currentThread().getName());
            }
        });
        directRun.run();

        Thread sleeper = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    System.out.println("Sleeping thread started.");
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    System.out.println("Sleeping thread was interrupted.");
                }
            }
        });

        sleeper.setName("EventWorker");
        sleeper.setPriority(Thread.NORM_PRIORITY);
        System.out.println("Thread name: " + sleeper.getName());
        System.out.println("Thread priority: " + sleeper.getPriority());
        sleeper.start();

        try {
            Thread.sleep(100);
            System.out.println("State while sleeping: " + sleeper.getState());
            sleeper.interrupt();
            sleeper.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Thread daemon = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Daemon thread runs in the background.");
            }
        });
        daemon.setDaemon(true);
        daemon.start();
        try {
            daemon.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void synchronizationDemo() {
        System.out.println("\n--- SYNCHRONIZATION ---");
        counter = 0;

        Runnable task = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    synchronized (lock) {
                        counter++;
                    }
                }
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Final counter value: " + counter);
        System.out.println("Expected value: 2000");
    }

    private static void producerConsumerDemo() {
        System.out.println("\n--- WAIT AND NOTIFY ---");
        final Object monitor = new Object();
        final String[] message = {null};

        Thread consumer = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (monitor) {
                    while (message[0] == null) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println("Consumer received: " + message[0]);
                }
            }
        });

        Thread producer = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (monitor) {
                    message[0] = "New event registration";
                    System.out.println("Producer created a message.");
                    monitor.notifyAll();
                }
            }
        });

        consumer.start();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        producer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
