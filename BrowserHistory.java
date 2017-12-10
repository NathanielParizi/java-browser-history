import java.util.ArrayList;
import java.util.List;

public final class BrowserHistory {
    private final List<String> pages = new ArrayList<>();
    private int current;
    private int last;

    public BrowserHistory(String homepage) {
        pages.add(homepage);
    }

    public void visit(String url) {
        int next = current + 1;
        if (next == pages.size()) pages.add(url);
        else pages.set(next, url);
        current = next;
        last = next;
    }

    public String back(int steps) {
        if (steps < 0) throw new IllegalArgumentException("Steps must be nonnegative");
        current -= Math.min(steps, current);
        return pages.get(current);
    }

    public String forward(int steps) {
        if (steps < 0) throw new IllegalArgumentException("Steps must be nonnegative");
        current += Math.min(steps, last - current);
        return pages.get(current);
    }

    public static void main(String[] args) {
        BrowserHistory history = new BrowserHistory("home");
        history.visit("docs");
        history.visit("examples");
        System.out.println(history.back(1));
        history.visit("reference");
        System.out.println(history.forward(1));
        System.out.println(history.back(10));
    }
}
