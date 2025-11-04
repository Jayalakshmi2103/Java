import java.util.Scanner;

class multiplication{
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Multiplication Table");
        System.out.println("Enter the start number:");
        int num1 = sc.nextInt();
        System.out.println("Enter the end number:");
        int num2 = sc.nextInt();
        System.out.println("Enter table number to calculate:");
        int table = sc.nextInt();
        for(int i=num1;i<=num2;i++){
            System.out.println(i+"*"+table+"="+(table*i));
        }

    }
}