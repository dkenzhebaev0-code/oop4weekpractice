package task1;

public class Main {
    public static void main(String[] args) {
        NumberStack s = new NumberStack();
        s.push(1);
        s.push(2);
        s.push(3);

        s.set(0, 99); // changes the bottom number

        System.out.println(s.pop()); // 3
        System.out.println(s.pop()); // 2
        System.out.println(s.pop()); // 99
    }
}