import java.util.Scanner;

//this program projects a mcdonalds menu

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println(" ________________________________________________");
        System.out.println("|                  Mcdonald's Menu               |");
        System.out.println("|                                                |");
        System.out.println("| 1. Cheese Burger       600 calories      $7.00 |");
        System.out.println("| 2. Slice of Pizza      250 calories      $4.00 |");
        System.out.println("| 3. Chicken Tenders     300 calories      $5.75 |");
        System.out.println("| 4. Motzarella Sticks   200 calories      $5.25 |");
        System.out.println("| 5. Big Mac             450 calories      $8.75 |");
        System.out.println("| 6. Lemonade            60 calories       $3.10 |");
        System.out.println("| 7. Water               0 calories        $1.50 |");
        System.out.println("|------------------------------------------------|");

        System.out.println();

        double TOTAL = 0.00;
        char option;
        char receipt;
        int totalCalories = 0;
        int countBurger = 0;
        int countPizza = 0;
        int countTenders = 0;
        int countMotzarella = 0;
        int countBigMac = 0;
        int countLemonade = 0;
        int countWater = 0;

        do {
            System.out.println("Enter yout option: ");
            int food = scanner.nextInt();

            boolean valid = true;

            switch (food) {

                case 1:
                    TOTAL += 7.00;
                    System.out.println("Cheese Burger       600 calories      $7.00");
                    countBurger++;
                    totalCalories += 600;
                    break;

                case 2:
                    TOTAL += 4.00;
                    System.out.println("Slice of Pizza      250 calories      $4.00");
                    countPizza++;
                    totalCalories += 250;
                    break;

                case 3:
                    TOTAL += 5.75;
                    System.out.println("Chicken Tenders     300 calories      $5.75");
                    countTenders++;
                    totalCalories += 300;
                    break;

                case 4:
                    TOTAL += 5.25;
                    System.out.println("Motzarella Sticks   200 calories      $5.25");
                    countMotzarella++;
                    totalCalories += 200;
                    break;

                case 5:
                    TOTAL += 8.75;
                    System.out.println("Big Mac             450 calories      $8.75");
                    countBigMac++;
                    totalCalories += 450;
                    break;

                case 6:
                    TOTAL += 3.10;
                    System.out.println("Lemonade            60 calories       $3.10");
                    countLemonade++;
                    totalCalories += 60;
                    break;

                case 7:
                    TOTAL += 1.50;
                    System.out.println("Water               0 calories        $1.50");
                    countWater++;
                    totalCalories += 0;
                    break;

                default:
                    System.out.println("This option is not valid. Enter a valid option: ");
                    valid = false;
                    break;

            }

            if (valid) {

                System.out.println("Current Total: $" + String.format("%.2f", TOTAL));
                System.out.println("Would you like to add more to your order? (y/n):");
                option = scanner.next().charAt(0);

            } else {
                option = 'y';
            }

        } while (option == 'y' || option == 'Y');

        System.out.println("The total amount of your order is $" + String.format("%.2f", TOTAL));


        System.out.println("Would you like your recipe? (y/n): ");
        receipt = scanner.next().charAt(0);

        System.out.println("");

        if (receipt == 'y' || receipt== 'Y'){

            System.out.println("##########################################");
            System.out.println("#           McDonald's receipt           #");
            System.out.println("#                                        #");
            if (countBurger > 0){

                System.out.println("# " + countBurger + " Cheese Burger                 $7.00  #");
            }
            if (countPizza > 0){

                System.out.println("# " + countPizza + " Slice of pizza                $4.00  #");
            }
            if (countTenders > 0){

                System.out.println("# " + countTenders + " Chicken Tenders               $5.75  #");
            }
            if (countMotzarella > 0){

                System.out.println("# " + countMotzarella + " Motzarella sticks             $5.25  #");
            }
            if (countBigMac > 0){

                System.out.println("# " + countBigMac + " Big Mac                       $8.75  #");
            }
            if (countLemonade > 0){

                System.out.println("# " + countLemonade + " Lemonade                      $3.10  #");
            }
            if (countWater > 0){

                System.out.println("# " + countWater + " Water                         $1.50  #");
            }

            System.out.println("#                                        #");

            System.out.println("# TOTAL: $" + TOTAL + "                           #");
            System.out.println("# TOTAL CALORIES: " + totalCalories + "                    #");
            System.out.println("#                                        #");
            System.out.println("##########################################");

        }
    }
}