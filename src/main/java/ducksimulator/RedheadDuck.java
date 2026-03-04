package ducksimulator;

public class RedheadDuck implements Quackable {
    private final Observable observable;

    public RedheadDuck() {
        observable = new Observable(this);
    }

    @Override
    public void quack() {
        System.out.println("Redhead Duck: Quack");
        notifyObservers();
    }

    @Override
    public String getName() {
        return "RedheadDuck";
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
