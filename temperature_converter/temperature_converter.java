import java.util.Scanner;
public class App {
    static Scanner scanner = new Scanner (System.in);
    public static void main(String[] args){
        
        int choice;
        boolean isRunning = true;

        while(isRunning){
            ShowMenu();
            System.out.print("Enter your choice : ");
            choice = scanner.nextInt();

            switch(choice){
                case 1 -> ShowResult(celsiusToFarenheit(getInput())); 
                case 2 -> ShowResult(farenheitToCelsius(getInput()));
                case 3 -> isRunning = false;
                default -> System.out.println("Your choice is invalid");
            }
        }

        scanner.close();
    }
    //CelsiusToFarenheit method()
    public static double celsiusToFarenheit(double celsius){
        double farenheit = (celsius * 9/5) + 32;
        return farenheit; 
    }
    //FarenheitToCelsius method()
    public static double farenheitToCelsius(double farenheit){
        double celsius = (farenheit - 32) * (5.0/9.0);
        return celsius;
    }
    //ShowResult method
    public static void ShowResult(double result){
        System.out.println("***************************");
        System.out.printf("Result: %.2f\n", result);
        System.out.println("***************************");
    }
    //ShowMenu method
    public static void ShowMenu(){
        System.out.println("***************************");
        System.out.println("  Temperature Converter");
        System.out.println("***************************");
        System.out.println("1.Celsius to Farenheit");
        System.out.println("2.Farenheit to Celsius");
        System.out.println("3.Quit");
        System.out.println("***************************");

    }
    //Getinput method
    public static double getInput(){
        System.out.print("Enter the temperature : ");
        return scanner.nextDouble();

    }


}

