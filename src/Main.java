//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static final Object LOCK_A = new Object();
    static final Object LOCK_B = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (LOCK_A) {
                sleep(10);
                synchronized (LOCK_B) {
                    System.out.println("T1 got A then B");
                }
            }
        }, "T1");
        Thread t2 = new Thread(() -> {
            synchronized (LOCK_A) {
                sleep(10);
                synchronized (LOCK_B) {
                    System.out.println("T2 got B then A");
                }
            }
        }, "T2");
t1.start();
t2.start();

    }

    private static void sleep(long i) {
        try {
            Thread.sleep(i);
        } catch (InterruptedException ignored) {
        }
    }
}