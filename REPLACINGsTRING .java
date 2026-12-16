// Note: Do not change the class name, method name, or method parameters.
// Complete the method body and write the main method logic.
import java.util.Scanner;
class Main {

    public String swapTextInRange(String original, int beginIndex, int endIndex, String newText) {
        // Use StringBuffer to swap characters in the given range with newText
        // Return the result as a String
 StringBuffer sb=new StringBuffer(original);
 sb.replace(beginIndex,endIndex,newText);
 return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String original=sc.nextLine();
        int beginIndex=sc.nextInt();
        int endIndex=sc.nextInt();
        sc.nextLine();
        String newText=sc.nextLine();
        Main obj=new Main();
        System.out.println(obj.swapTextInRange(original,beginIndex,endIndex,newText));
        
    }
}
