package service;


import java.util.Stack;

public class Undo {

    private static Undo instance;
    private Stack<String> history;

    private Undo() {
        this.history = new Stack<>();
    }

    public static Undo getInstance() {
        if(instance == null) {
            instance = new Undo();
        }
        return instance;
    }

    public void addCommand(String command) {
        history.push(command);
    }

    public String undoCommand() {
        if(history.isEmpty()) {
            return null;
        }
        return history.pop();
    }

    public void showHistory() {
        if(history.isEmpty()) {
            System.out.println("The history is empty.");
        }
        history.forEach(System.out::println);
    }

    public int getHistorySize() {
        return history.size();
    }
}
