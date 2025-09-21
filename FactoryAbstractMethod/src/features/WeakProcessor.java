package features;

public class WeakProcessor implements Processor {

    @Override
    public void on() {
        System.out.println("Weak Processor on");
    }

}
