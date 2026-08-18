public class Portfolio {

    private Stock[] stocks;
    private int[] quantities;
    private Transaction[] transactions;

    private int stockCount;
    private int transactionCount;

    private double balance;

    public Portfolio() {

        stocks = new Stock[100];
        quantities = new int[100];
        transactions = new Transaction[200];

        stockCount = 0;
        transactionCount = 0;

        balance = 100000.00;
    }

    private int findStock(String symbol) {

        for (int i = 0; i < stockCount; i++) {

            if (stocks[i].getSymbol().equalsIgnoreCase(symbol)) {
                return i;
            }
        }

        return -1;
    }

    public void buyStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0.");
            return;
        }

        if (transactionCount >= transactions.length) {
            System.out.println("Transaction history is full.");
            return;
        }

        double totalCost = stock.getPrice() * quantity;

        if (totalCost > balance) {
            System.out.println("Insufficient balance.");
            System.out.printf(
                    "Required: ₹%.2f%n",
                    totalCost
            );
            System.out.printf(
                    "Available: ₹%.2f%n",
                    balance
            );
            return;
        }

        int index = findStock(stock.getSymbol());

        if (index != -1) {

            quantities[index] += quantity;

        } else {

            if (stockCount >= stocks.length) {
                System.out.println("Portfolio is full.");
                return;
            }

            stocks[stockCount] = stock;
            quantities[stockCount] = quantity;

            stockCount++;
        }

        Transaction transaction = new Transaction(
                "BUY",
                stock,
                quantity,
                stock.getPrice()
        );

        transactions[transactionCount] = transaction;
        transactionCount++;

        balance -= totalCost;

        System.out.println(
                "\nBought " + quantity +
                " shares of " +
                stock.getSymbol()
        );

        System.out.printf(
                "Total Cost: ₹%.2f%n",
                totalCost
        );

        System.out.printf(
                "Remaining Balance: ₹%.2f%n",
                balance
        );
    }

    public void sellStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0.");
            return;
        }

        if (transactionCount >= transactions.length) {
            System.out.println("Transaction history is full.");
            return;
        }

        int index = findStock(stock.getSymbol());

        if (index == -1) {
            System.out.println("You do not own this stock.");
            return;
        }

        if (quantity > quantities[index]) {
            System.out.println("Not enough shares to sell.");
            System.out.println(
                    "You currently own: " +
                    quantities[index] +
                    " shares."
            );
            return;
        }

        double totalValue = stock.getPrice() * quantity;

        quantities[index] -= quantity;

        Transaction transaction = new Transaction(
                "SELL",
                stock,
                quantity,
                stock.getPrice()
        );

        transactions[transactionCount] = transaction;
        transactionCount++;

        balance += totalValue;

        if (quantities[index] == 0) {

            for (int i = index; i < stockCount - 1; i++) {

                stocks[i] = stocks[i + 1];
                quantities[i] = quantities[i + 1];
            }

            stocks[stockCount - 1] = null;
            quantities[stockCount - 1] = 0;

            stockCount--;
        }

        System.out.println(
                "\nSold " + quantity +
                " shares of " +
                stock.getSymbol()
        );

        System.out.printf(
                "Total Received: ₹%.2f%n",
                totalValue
        );

        System.out.printf(
                "Available Balance: ₹%.2f%n",
                balance
        );
    }

    public void displayPortfolio() {

        if (stockCount == 0) {
            System.out.println("\nPortfolio is empty.");
            return;
        }

        System.out.println(
                "\n----------- PORTFOLIO -----------"
        );

        System.out.println(
                "Symbol   Name                 Quantity   Price       Value"
        );

        System.out.println(
                "------------------------------------------------------------"
        );

        double totalValue = 0;

        for (int i = 0; i < stockCount; i++) {

            double value =
                    quantities[i] *
                    stocks[i].getPrice();

            System.out.printf(
                    "%-8s %-20s %-10d %-11.2f %.2f%n",
                    stocks[i].getSymbol(),
                    stocks[i].getName(),
                    quantities[i],
                    stocks[i].getPrice(),
                    value
            );

            totalValue += value;
        }

        System.out.println(
                "------------------------------------------------------------"
        );

        System.out.printf(
                "Total Portfolio Value: ₹%.2f%n",
                totalValue
        );
    }

    public void displayTransactions() {

        if (transactionCount == 0) {
            System.out.println(
                    "\nNo transactions available."
            );
            return;
        }

        System.out.println(
                "\n----------- TRANSACTION HISTORY -----------"
        );

        System.out.println(
                "Type   Symbol   Name                 Quantity   Price       Total"
        );

        System.out.println(
                "----------------------------------------------------------------"
        );

        for (int i = 0; i < transactionCount; i++) {

            Transaction transaction =
                    transactions[i];

            System.out.printf(
                    "%-6s %-8s %-20s %-10d %-11.2f %.2f%n",
                    transaction.getType(),
                    transaction.getStock().getSymbol(),
                    transaction.getStock().getName(),
                    transaction.getQuantity(),
                    transaction.getPrice(),
                    transaction.getTotalValue()
            );
        }

        System.out.println(
                "----------------------------------------------------------------"
        );
    }

    public void displayBalance() {

        System.out.printf(
                "\nAvailable Balance: ₹%.2f%n",
                balance
        );
    }
}