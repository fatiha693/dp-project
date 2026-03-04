package ducksimulator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Flock implements Quackable, Iterable<Quackable> {
    private final List<Quackable> quackers = new ArrayList<>();

    public void add(Quackable quacker) {
        quackers.add(quacker);
    }

    @Override
    public void quack() {
        Iterator<Quackable> iterator = iterator();
        while (iterator.hasNext()) {
            iterator.next().quack();
        }
    }

    @Override
    public Iterator<Quackable> iterator() {
        return quackers.iterator();
    }

    @Override
    public String getName() {
        return "Flock";
    }

    @Override
    public void registerObserver(Observer observer) {
        for (Quackable quacker : quackers) {
            quacker.registerObserver(observer);
        }
    }

    @Override
    public void notifyObservers() {
    }
}
