import java.util.Scanner;
public class f5{

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int number = sc.nextInt();


        if (number%2==0){

            System.out.println(number+  "the number is the even no");

            System.out.println("hi hello we are printing the even no  ");
        }
        else{
            System.out.println(number+ " the number is odd no");
            System.out.println("hi hello odd no is printed ");
        }



    }
    
}