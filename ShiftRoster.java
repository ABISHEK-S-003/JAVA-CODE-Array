import java.util.Arrays;
import java.util.List;
public class ShiftRoster {
    static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }
    public static void main(String[] args) {
        String[] roster = {"Manager", "Worker", "Security"};
        List<String> list = resetShiftRoster(roster, "OPEN");
        System.out.println(list);
        list.set(0, "Manager");
        System.out.println(Arrays.toString(roster));
        try {
            list.add("Worker");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements!");
        }
    }
}