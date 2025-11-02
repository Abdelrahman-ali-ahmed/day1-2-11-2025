import  java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main (String[] args){
        int age ;
        double average= 11.5 ;
        char grade= 'A';
        boolean isStudent=false;
        String name ;
        Scanner scanner= new Scanner(System.in);
        Random random=new Random();
        int number;
        number=random.nextInt(1,6);
        System.out.println("number"+number);
        System.out.print("inter your name :");
        name= scanner.nextLine();
        System.out.print("inter your age :");
        age=scanner.nextInt();
        System.out.println("hello");
        System.out.println("magic");
        System.out.println("age:"+age);
        System.out.println("average:"+average);
        System.out.println("grade: "+grade);
        System.out.println("isStudent: "+isStudent);
        System.out.println("name: "+name);
        scanner.close();

    }
}
