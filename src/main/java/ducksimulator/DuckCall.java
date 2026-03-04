package ducksimulator;

public class DuckCall implements Quackable {
    private final Observable observable;

    public DuckCall() {
        observable = new Observable(this);
    }

    @Override
    public void quack() {
        System.out.println("Duck Call: Kwak");
        notifyObservers();
    }

    @Override
    public String getName() {
        return "DuckCall";
    }

    @Override
    public void registerObserver(Observer observer) {
        observable.registerObserver(observer);
    }

    @Override
    public void notifyObservers() {
        observable.notifyObservers();
    }
}
