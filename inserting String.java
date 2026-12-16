// Note: Do not change the class name, method name, or method parameters.
// Complete the method body and write the main method logic.
import java.util.Scanner;
class Main {

    public String placeTextAt(String original, int position, String text) {
        // Use StringBuffer to place text at the given position
        // Return the result as a String
        StringBuffer sb=new StringBuffer(original);
        sb.insert(position,text);
        
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String original=sc.nextLine();
        int position=sc.nextInt();
        sc.nextLine();
        String text=sc.nextLine();
        Main obj=new Main();
        System.out.println(obj.placeTextAt(original,position,text));
        
    }
}
