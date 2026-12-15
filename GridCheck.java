import java.util.Arrays;
public class GridCheck {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }
    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }
    public static void main(String[] args) {
        Object[][] a = {{"Abishek", 20, new Object[]{10, 20}}};
        Object[][] b = {{"Abishek", 20, new Object[]{10, 20}}};
        System.out.println("Equal: " + areSheetsEqual(a, b));
        System.out.println("Digest A: " + sheetDigest(a));
        System.out.println("Digest B: " + sheetDigest(b));
    }
}