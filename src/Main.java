import java.util.Scanner;

public class Main {

    private static boolean passwordOk(String pass) {
        return "abdulbasit".equals(pass);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DynamicFunction d1 = new DynamicFunction();

        System.out.println("WELCOME TO PROPERTY ESTATE AGENCY");

        while (true) {
            System.out.println("ENTER THE PASSWORD:");
            String p = sc.nextLine();

            if (!passwordOk(p)) {
                System.out.println("Access denied! Incorrect password.");
                System.out.println("1 : TRY AGAIN");
                System.out.println("2 : EXIT");

                String choice = sc.nextLine().trim();
                if ("2".equals(choice)) return;
                continue;
            }

            System.out.println("Access granted!");
            break;
        }

        while (true) {
            System.out.println();
            System.out.println("1 : VIEW ALL PLOTS (SORTED BY PRICE THEN ID)");
            System.out.println("2 : ADD A PLOT");
            System.out.println("3 : REMOVE A PLOT");
            System.out.println("4 : UPDATE A PLOT");
            System.out.println("5 : BOOK A PLOT");
            System.out.println("6 : SEARCH A PLOT BY NAME");
            System.out.println("7 : EXIT");
            System.out.println("CHOOSE AN OPTION:");

            String optLine = sc.nextLine().trim();
            int opt;
            try {
                opt = Integer.parseInt(optLine);
            } catch (NumberFormatException e) {
                System.out.println("WRONG INPUT");
                continue;
            }

            switch (opt) {
                case 1:
                    System.out.println("---- SORTED BY PRICE ----");
                    d1.viewAllByPrice();
                    System.out.println("---- SORTED BY ID ----");
                    d1.viewAllById();
                    break;
                case 2:
                    d1.addPlot(sc);
                    break;
                case 3:
                    d1.removePlot(sc);
                    break;
                case 4:
                    d1.updatePlot(sc);
                    break;
                case 5:
                    d1.bookPlot(sc);
                    break;
                case 6:
                    d1.searchPlotByName(sc);
                    break;
                case 7:
                    return;
                default:
                    System.out.println("WRONG INPUT");
            }

            System.out.println("DO YOU WANT TO CONTINUE? (1 = YES, 2 = NO)");
            String cont = sc.nextLine().trim();
            if ("2".equals(cont)) return;
        }
    }
}