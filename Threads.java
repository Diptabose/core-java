/**
 * 
 * We can do threading in 2 ways
 * 1) Use the Thread class
 * By extending the Thread class, we need to put a run method that the Thread
 * class start() can call to do the concurrent execution.
 *
 * 2) Use the Runnable Interface.
 * But by extending the Thread class, we are not able to do the inheritance,
 * since Java doesn't support multiple inheritance.
 * So use the Runnable interface.
 * Implement the run() method and use the Thread class to run them.
 * 
 */

class ThreadA extends Thread {

    public void show() {
        for (int i = 0; i < 400; i++) {
            System.out.println("Thread A " + i);
        }
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Thread A with run " + i);
        }
    }
}

class ThreadB extends Thread {
    public void show() {
        for (int i = 0; i < 400; i++) {
            System.out.println("Thread B " + i);
        }
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Thread B with run " + i);
        }
    }
}

class ThreadRunnableA implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Thread A Runnable with run " + i);
        }
    }
}

class ThreadRunnableB implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Thread B Runnable with run " + i);
        }
    }

}

class Counter {
    private  int counter = 0;

    public synchronized void increment() {
        this.counter++;
    }

    public int getCounter() {
        return this.counter;
    }
}

public class Threads {

    public static void main(String[] args) {

        ThreadA ta = new ThreadA();
        ThreadB tb = new ThreadB();

        // Nothing happended yet.
        // ta.show();
        // tb.show();

        // Inorder to start the threads we need to use the start method.
        // ta.start();
        // tb.start();

        // Run the runnables.

        Runnable A = new ThreadRunnableA();
        Runnable B = new ThreadRunnableB();

        Thread t1 = new Thread(A);
        Thread t2 = new Thread(B);

        // t1.start();
        // t2.start();

        // // We can wait the main thread by calling the join method.
        // try {
        // t1.join();
        // t2.join();
        // } catch (InterruptedException e) {

        // e.printStackTrace();
        // }

        /**
         * 
         * Since the Runnable is a Functional Interface
         * We can use Lambda functions.
         */

        Counter counter = new Counter();
        Runnable a1 = new Runnable() {
            public void run() {

                for (int i = 0; i < 10000; i++)
                    counter.increment();
            }
        };

        Runnable a2 = new Runnable() {
            public void run() {
                for (int i = 0; i < 10000; i++)
                    counter.increment();
            }
        };

        Thread ta1 = new Thread(a1);
        Thread ta2 = new Thread(a2);

        ta1.start();
        ta2.start();

        try {
            ta1.join();
            ta2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Lets see the count - Without the synchornized keyword this is inconsistent.
        System.out.println("The counter value is " + counter.getCounter());

    }

}
