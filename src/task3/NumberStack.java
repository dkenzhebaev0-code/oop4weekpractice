package task3;

public class NumberStack {
    private final IntList list = new IntList();
    private final String name;
    private final History history;

    public NumberStack(String name, History history) {
        this.name = name;
        this.history = history;
    }

    public void push(int x) {
        list.add(x);
        history.write(name + ": push " + x);
    }

    public int pop() {
        int value = list.removeLast();
        history.write(name + ": pop " + value);
        return value;
    }

    public int peek() {
        return list.get(list.size() - 1);
    }

    public int size() {
        return list.size();
    }
}
