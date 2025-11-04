import java.util.Scanner;

class SimpleCalculator{
    public static  void main(String[]args)
    {
    Scanner sc=new Scanner(System.in);
    while(true)
    {
    System.out.println("lets calculate values:");
    System.out.println("enter  first number:");
    double num1 = sc.nextDouble();
    System.out.println("enter your second number:");
    double num2 = sc.nextDouble();
    sc.nextLine();
    System.out.println("+ for Addition\n - for Subtraction\n * for Multiplication\n / for Division");
    System.out.println("Enter your operation:");
    String input = sc.nextLine();
    switch(input)
    {
        case "+" : 
                  System.out.println(num1+num2);
                  break;
        case "-" :
                  System.out.println(num1-num2);
                  break;
        case "*" :         
                  System.out.println(num1*num2);
                  break;
        case "/" :
            if(num2==0){
                System.out.println("Zero by division is not allowed");
            }
            else{
                System.out.println(num1/num2);
            }
                  
            break;
        default:
                 System.out.println("Invalid Option");          

    }
    
    System.out.println("enter y to continue:");
    String input2 = sc.nextLine();
    if(input2.equals("y") || input2.equals("Y")){
        continue;
    }
    else{
        break;
    }
    }
    }
}