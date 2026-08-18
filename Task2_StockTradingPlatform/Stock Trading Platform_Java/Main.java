import java.util.Scanner;

public class Main {

    static void displayStocks(Stock[] stocks) {

        System.out.println(
                "\n----------- AVAILABLE STOCKS -----------"
        );

        System.out.println(
                "Symbol   Name                 Price"
        );

        System.out.println(
                "----------------------------------------"
        );

        for (int i = 0; i < stocks.length; i++) {

            System.out.printf(
                    "%-8s %-20s ₹%.2f%n",
                    stocks[i].getSymbol(),
                    stocks[i].getName(),
                    stocks[i].getPrice()
            );
        }

        System.out.println(
                "----------------------------------------"
        );
    }

    static Stock findStock(
            Stock[] stocks,
            String symbol) {

        for (int i = 0; i < stocks.length; i++) {

            if (stocks[i]
                    .getSymbol()
                    .equalsIgnoreCase(symbol)) {

                return stocks[i];
            }
        }

        return null;
    }

    static int getValidQuantity(Scanner sc) {

        while (true) {

            System.out.print(
                    "Enter quantity: "
            );

            if (sc.hasNextInt()) {

                int quantity = sc.nextInt();

                if (quantity > 0) {
                    return quantity;
                }

                System.out.println(
                        "Quantity must be greater than 0."
                );

            } else {

                System.out.println(
                        "Invalid input! Please enter a whole number."
                );

                sc.next();
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock[] stocks = new Stock[5];

        stocks[0] =
                new Stock(
                        "AAPL",
                        "Apple",
                        180.00
                );

        stocks[1] =
                new Stock(
                        "TSLA",
                        "Tesla",
                        250.00
                );

        stocks[2] =
                new Stock(
                        "MSFT",
                        "Microsoft",
                        420.00
                );

        stocks[3] =
                new Stock(
                        "AMZN",
                        "Amazon",
                        190.00
                );

        stocks[4] =
                new Stock(
                        "GOOGL",
                        "Google",
                        175.00
                );

        Portfolio portfolio =
                new Portfolio();

        while (true) {

            System.out.println(
                    "\n========================================"
            );

            System.out.println(
                    "       STOCK TRADING PLATFORM"
            );

            System.out.println(
                    "========================================"
            );

            System.out.println(
                    "1. View Available Stocks"
            );

            System.out.println(
                    "2. Buy Stock"
            );

            System.out.println(
                    "3. Sell Stock"
            );

            System.out.println(
                    "4. View Portfolio"
            );

            System.out.println(
                    "5. View Transaction History"
            );

            System.out.println(
                    "6. View Balance"
            );

            System.out.println(
                    "7. Exit"
            );

            System.out.print(
                    "\nEnter Your Choice: "
            );

            if (!sc.hasNextInt()) {

                System.out.println(
                        "Invalid input! Please enter a number."
                );

                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            // VIEW STOCKS
            if (choice == 1) {

                displayStocks(stocks);
            }

            // BUY STOCK
            else if (choice == 2) {

                sc.nextLine();

                System.out.print(
                        "Enter stock symbol: "
                );

                String symbol =
                        sc.nextLine();

                Stock stock =
                        findStock(
                                stocks,
                                symbol
                        );

                if (stock == null) {

                    System.out.println(
                            "Stock not found."
                    );

                } else {

                    int quantity =
                            getValidQuantity(sc);

                    portfolio.buyStock(
                            stock,
                            quantity
                    );
                }
            }

            // SELL STOCK
            else if (choice == 3) {

                sc.nextLine();

                System.out.print(
                        "Enter stock symbol: "
                );

                String symbol =
                        sc.nextLine();

                Stock stock =
                        findStock(
                                stocks,
                                symbol
                        );

                if (stock == null) {

                    System.out.println(
                            "Stock not found."
                    );

                } else {

                    int quantity =
                            getValidQuantity(sc);

                    portfolio.sellStock(
                            stock,
                            quantity
                    );
                }
            }

            // VIEW PORTFOLIO
            else if (choice == 4) {

                portfolio.displayPortfolio();
            }

            // VIEW TRANSACTIONS
            else if (choice == 5) {

                portfolio.displayTransactions();
            }

            // VIEW BALANCE
            else if (choice == 6) {

                portfolio.displayBalance();
            }

            // EXIT
            else if (choice == 7) {

                System.out.println(
                        "\nExiting Stock Trading Platform..."
                );

                break;
            }

            else {

                System.out.println(
                        "Invalid choice!"
                );
            }
        }

        sc.close();
    }
}