public class Main {
    public static void main(String[] args) {
        Foo foo = new Foo();

        Thread firstThread = new Thread(foo::first);
        Thread secondThread = new Thread(foo::second);
        Thread thirdThread = new Thread(foo::third);

        secondThread.start();
        thirdThread.start();
        firstThread.start();

    }

}



