import java.util.ArrayList;

public class Stack<T> {

    private ArrayList<T> elements = new ArrayList<>();

    public void push(T item) {
        elements.add(item);
        System.out.println(item + " pushed into stack");
    }

    public T pop() {
        if (elements.isEmpty()) {
            System.out.println("Stack Underflow");
            return null;
        }
        return elements.remove(elements.size() - 1);
    }

    public void display() {
        System.out.println("Stack elements: " + elements);
    }
}