import java.util.Arrays;
class Event {
    String name;
    Event(String name) {
        this.name = name;
    }
}
public class QueueExpansion {
    static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length)
            throw new IllegalArgumentException("Capacity cannot decrease");
        return Arrays.copyOf(current, newCapacity);
    }
    public static void main(String[] args) {
        Event[] events = {new Event("Login"), new Event("Logout")};
        Event[] newEvents = growQueue(events, 5);
        for (Event e : newEvents)
            System.out.println(e == null ? "null" : e.name);
    }
}