// ============================================================
// StackManager.java
// Maintains the last N parking operations using a Stack (LIFO)
// DSA: Stack — Last In, First Out
//      Used to track "recent operations" like an undo history
// OOP: Encapsulation
// ============================================================

import java.util.Stack;

public class StackManager {

    // Each item pushed onto the stack is a one-line operation string
    private Stack<String> recentOperations;
    private static final int MAX_DISPLAY = 10; // show last 10 operations

    public StackManager() {
        recentOperations = new Stack<>();
    }

    // Push a new operation description onto the stack
    public void push(String operation) {
        recentOperations.push(operation);
    }

    // Display recent operations (top of stack = most recent)
    public void displayRecentOperations() {
        System.out.println("\n  ========== RECENT OPERATIONS (Stack - LIFO) ==========");
        if (recentOperations.isEmpty()) {
            System.out.println("  No operations performed yet.");
            return;
        }

        // Copy to temp stack so we don't destroy the original
        Stack<String> temp = new Stack<>();
        temp.addAll(recentOperations);

        int count = 0;
        System.out.println("  (Most recent first)");
        System.out.println("  " + "-".repeat(50));
        while (!temp.isEmpty() && count < MAX_DISPLAY) {
            System.out.println("  " + (count + 1) + ". " + temp.pop());
            count++;
        }
        System.out.println("  " + "-".repeat(50));
    }

    public int getSize() { return recentOperations.size(); }
}
