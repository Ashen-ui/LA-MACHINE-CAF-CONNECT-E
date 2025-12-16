import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Stocks stocks = new Stocks();
        Credit credit = new Credit();
        Coffee coffee = new Coffee();

        System.out.println("----------------------------------------------------------------------------");
        System.out.println
        (
            "State : \nWater : " + stocks.water + " | Grains : " + stocks.grains + " | Cups : " + stocks.cups
        );
        System.out.println("Credit : " + credit.credit_amount);

        if (stocks.usage < 5)
        {
            System.out.println("Pannes : OK");

        }
        else if (stocks.usage >= 5)
        {
            System.out.println("Pannes : Non OK");
        }
        System.out.println("\nChoose and option");
        System.out.println("1.Inserer une piece(+0.50c)");
        System.out.println("2.Order an espresso(1.50€");
        System.out.println("3.Order a Big Cup of Black Coffee(2.00€)");
        System.out.println("4.Maintenance Menu");
        System.out.println("5.Exit");
        
        double choice = scanner.nextDouble();
        if (choice == 1)
        {
            credit.credit_amount += 0.50;
        }
        if (choice == 2 && credit.credit_amount >= 1.50)
        {
            coffee.make_coffee(10, 10, 1, 1);
        }
        else if (choice == 3 && credit.credit_amount == 2.00)
        {

        }
    }
}
