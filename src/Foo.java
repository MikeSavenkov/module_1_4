import java.util.concurrent.CountDownLatch;

public class Foo {

    CountDownLatch countDownLatch1;
    CountDownLatch countDownLatch2;

    Foo() {
        countDownLatch1 = new CountDownLatch(1);
        countDownLatch2 = new CountDownLatch(1);
    }
    public void first() {
        System.out.print("first");
        countDownLatch1.countDown();
    }
    public void second() {
        try {
            countDownLatch1.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.print("second");
        countDownLatch2.countDown();
    }
    public void third() {
        try {
            countDownLatch2.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.print("third");
    }
}
