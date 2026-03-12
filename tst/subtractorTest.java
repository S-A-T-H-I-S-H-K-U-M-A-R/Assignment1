package tst;
import src.subtractor;

public class subtractorTest {
    public static void main(String[] args) {
        subtractor sub = new subtractor();
        int result = sub.subtract(10, 4);
        
        if (result == 6) {
            System.out.println("Test Passed: 10 - 4 = " + result);
        } else {
            System.out.println("Test Failed: Expected 6, got " + result);
        }
    }
}
