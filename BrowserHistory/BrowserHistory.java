package BrowserHistory;
class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {

    private Node top;
    private int size;

    Stack() {
        top = null;
        size = 0;
    }

    void push(String value) {
        Node newNode = new Node(value);

        newNode.next = top;
        top = newNode;

        size++;
    }

    String pop() {

        if (isEmpty()) {
            return null;
        }

        String value = top.data;
        top = top.next;

        size--;

        return value;
    }

    String peek() {

        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    boolean isEmpty() {
        return top == null;
    }

    int size() {
        return size;
    }
}

public class BrowserHistory {

    private Stack history;

    BrowserHistory() {
        history = new Stack();
    }

    void visit(String url) {

        history.push(url);
        System.out.println("Visited: " + url);
    }

    void back() {

        if (history.isEmpty()) {
            System.out.println("No history available.");
            return;
        }

        if (history.size() == 1) {
            System.out.println("Cannot go back. Only one page in history.");
            return;
        }

        history.pop(); // remove current page

        String previousPage = history.peek();

        System.out.println("Back to: " + previousPage);
    }

    void showCurrentPage() {

        if (history.isEmpty()) {
            System.out.println("No pages visited.");
        } else {
            System.out.println("Current page: " + history.peek());
        }
    }
}
