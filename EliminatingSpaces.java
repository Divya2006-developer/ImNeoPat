import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner o=new Scanner(System.in);
        String input=o.nextLine();
        String res=input.replaceAll("\\s+","");
        System.out.println(res);
    }
}
