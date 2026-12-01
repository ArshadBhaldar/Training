package Day7.MultipleThread;


class MyThread extends Thread {

    MyThread(String name) {
        super(name);
        }
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + ": " + i);
            }
    }
}




