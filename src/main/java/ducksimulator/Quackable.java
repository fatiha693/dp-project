package ducksimulator;

public interface Quackable extends QuackObservable {
    void quack();
    String getName();
}
