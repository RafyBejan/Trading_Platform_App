import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TradingSystemFacade system = new TradingSystemFacade();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
    
            System.out.println("  1. Register                          ");
            System.out.println("  2. Login                             ");
            System.out.println("  3. Logout                            ");
            System.out.println("  4. View Market                       ");
            System.out.println("  5. Buy                               ");
            System.out.println("  6. Sell                              ");
            System.out.println("  7. View Portfolio                    ");
            System.out.println("  8. View Transaction History          ");
            System.out.println("  9. Set Auto Trading                  ");
            System.out.println("  10. Simulate Price Change            ");
            System.out.println("  0. Exit                              ");
            System.out.print("Choose option: ");
            
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Username: ");
                    String regUser = scanner.nextLine();
                    System.out.print("Password: ");
                    String regPass = scanner.nextLine();
                    system.registerUser(regUser, regPass);
                    break;

                case "2":
                    System.out.print("Username: ");
                    String logUser = scanner.nextLine();
                    System.out.print("Password: ");
                    String logPass = scanner.nextLine();
                    if (system.loginUser(logUser, logPass)) {
                        System.out.println("✅ Logged in successfully!");
                    } else {
                        System.out.println("❌ Invalid credentials!");
                    }
                    break;

                case "3":
                    system.logoutUser();
                    System.out.println("✅ Logged out!");
                    break;

                case "4":
                    system.printMarket();
                    break;

                case "5":
                    System.out.print("Symbol (e.g., AAPL, BTC): ");
                    String buySym = scanner.nextLine().toUpperCase();
                    System.out.print("Quantity: ");
                    int buyQty = Integer.parseInt(scanner.nextLine());
                    System.out.print("Strategy (day/long): ");
                    String strat = scanner.nextLine();
                    system.buy(buySym, buyQty, strat);
                    break;

                case "6":
                    System.out.print("Symbol: ");
                    String sellSym = scanner.nextLine().toUpperCase();
                    System.out.print("Quantity: ");
                    int sellQty = Integer.parseInt(scanner.nextLine());
                    system.sell(sellSym, sellQty);
                    break;

                case "7":
                    system.printPortfolio();
                    break;

                case "8":
                    system.printHistory();
                    break;

                case "9":
                    System.out.print("Symbol: ");
                    String autoSym = scanner.nextLine().toUpperCase();
                    System.out.print("Buy threshold (auto-buy when price < this): ");
                    double buyTh = Double.parseDouble(scanner.nextLine());
                    System.out.print("Sell threshold (auto-sell when price > this): ");
                    double sellTh = Double.parseDouble(scanner.nextLine());
                    system.setAutoTrading(autoSym, buyTh, sellTh);
                    break;

                case "10":
                    System.out.print("Symbol: ");
                    String simSym = scanner.nextLine().toUpperCase();
                    System.out.print("New Price: ");
                    double newPrice = Double.parseDouble(scanner.nextLine());
                    system.simulatePriceChange(simSym, newPrice);
                    break;

                case "0":
                    running = false;
                    System.out.println("👋 Goodbye!");
                    break;

                default:
                    System.out.println("❌ Invalid option!");
            }
            
            System.out.println();
        }
        
        scanner.close();
    }
}
