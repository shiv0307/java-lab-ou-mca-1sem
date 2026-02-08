class SharedResource {

    synchronized void display(String msg) {
        System.out.print("[ " + msg);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println(" ]");
    }
}

class MyThread extends Thread {
    SharedResource resource;
    String message;

    MyThread(SharedResource res, String msg) {
        resource = res;
        message = msg;
    }

    public void run() {
        resource.display(message);
    }
}

class SynchronizationDemo {
    public static void main(String[] args) {

        SharedResource obj = new SharedResource();

        MyThread t1 = new MyThread(obj, "Thread One");
        MyThread t2 = new MyThread(obj, "Thread Two");
        MyThread t3 = new MyThread(obj, "Thread Three");

        t1.start();
        t2.start();
        t3.start();
    }
}
