import java.util.*;

// Stock Class
class Stock {
    String symbol;
    String name;
    double price;

    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }
}

// Transaction Class
class Transaction {
    String type;
    String symbol;
    int quantity;
    double totalAmount;

    public Transaction(String type, String symbol, int quantity, double totalAmount) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    public void display() {
        System.out.println(type + " | " + symbol + " | Qty: " + quantity +
                " | Amount: ₹" + totalAmount);
    }
}

// User Class
class User {
    String name;
    double balance;
    HashMap<String, Integer> portfolio;
    ArrayList<Transaction> history;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        portfolio = new HashMap<>();
        history = new ArrayList<>();
    }

    public void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;

        if (cost > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= cost;

        portfolio.put(stock.symbol,
                portfolio.getOrDefault(stock.symbol, 0) + qty);

        history.add(new Transaction("BUY", stock.symbol, qty, cost));

        System.out.println("Stock Purchased Successfully.");
    }

    public void sellStock(Stock stock, int qty) {

        if (!portfolio.containsKey(stock.symbol) ||
                portfolio.get(stock.symbol) < qty) {

            System.out.println("Not enough shares to sell.");
            return;
        }

        double amount = stock.price * qty;

        balance += amount;

        portfolio.put(stock.symbol,
                portfolio.get(stock.symbol) - qty);

        if (portfolio.get(stock.symbol) == 0)
            portfolio.remove(stock.symbol);

        history.add(new Transaction("SELL", stock.symbol, qty, amount));

        System.out.println("Stock Sold Successfully.");
    }

    public void displayPortfolio() {

        System.out.println("\n----- Portfolio -----");

        if (portfolio.isEmpty()) {
            System.out.println("No Stocks Purchased.");
        } else {
            for (String stock : portfolio.keySet()) {
                System.out.println(stock + " : " + portfolio.get(stock) + " shares");
            }
        }

        System.out.println("Available Balance: ₹" + balance);
    }

    public void displayTransactions() {

        System.out.println("\n----- Transaction History -----");

        if (history.isEmpty()) {
            System.out.println("No Transactions.");
        } else {
            for (Transaction t : history) {
                t.display();
            }
        }
    }
}

// Main Class
public class StockTradingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("TCS", "Tata Consultancy Services", 3500));
        market.add(new Stock("INFY", "Infosys", 1600));
        market.add(new Stock("RELI", "Reliance", 2900));
        market.add(new Stock("HDFC", "HDFC Bank", 1800));

        User user = new User("Saloni", 100000);

        while (true) {

            System.out.println("\n====== STOCK TRADING SYSTEM ======");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nMarket Data");

                    for (int i = 0; i < market.size(); i++) {
                        Stock s = market.get(i);

                        System.out.println((i + 1) + ". " +
                                s.symbol + " - " +
                                s.name + " - ₹" + s.price);
                    }
                    break;

                case 2:

                    System.out.print("Enter Stock Number: ");
                    int buy = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    user.buyStock(market.get(buy - 1), qty);

                    break;

                case 3:

                    System.out.print("Enter Stock Number: ");
                    int sell = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    user.sellStock(market.get(sell - 1), sellQty);

                    break;

                case 4:
                    user.displayPortfolio();
                    break;

                case 5:
                    user.displayTransactions();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}