import java.util.Scanner;

public class CarCareChoice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a service: ");
        String service = input.nextLine().toLowerCase();

        switch (service) {
            case "oil change":
                System.out.println("Oil Change costs $25");
                break;

            case "tire rotation":
                System.out.println("Tire Rotation costs $22");
                break;

            case "car wash":
                System.out.println("Car Wash costs $10");
                break;

            default:
                System.out.println("Error: Service not found.");
        }
    }
}
