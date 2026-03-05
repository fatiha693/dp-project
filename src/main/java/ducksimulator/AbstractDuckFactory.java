package ducksimulator;

public interface AbstractDuckFactory {
    Quackable createMallardDuck();
    Quackable createRedheadDuck();
    Quackable createRubberDuck();
}