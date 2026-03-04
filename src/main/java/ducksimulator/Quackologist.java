package ducksimulator;

public class Quackologist implements Observer {
    @Override
    public void update(QuackObservable duck) {
        if (duck instanceof Quackable quackable) {
            System.out.println("Quackologist: " + quackable.getName() + " just quacked.");
        }
    }
}
