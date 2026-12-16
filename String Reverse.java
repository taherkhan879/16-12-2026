// Note: Do not change the class name, method name, or method parameters.
// Complete the method body and write the main method logic.
import java.util.Scanner;
class Main {

    public String flipText(String text) {
        // Use StringBuffer to flip the order of characters
        // Return the result as a String
        StringBuffer sb=new StringBuffer(text);
        sb.reverse();
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String text=sc.nextLine();
        Main obj=new Main();
        System.out.println(obj.flipText(text));
    }
}
