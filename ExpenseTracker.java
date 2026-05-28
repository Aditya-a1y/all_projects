import java.io.*;
import java.time.LocalDate;
import java.util.*;

class Expense implements Serializable {
    double amount;
    String category;
    LocalDate date;

    Expense(double a, String c, LocalDate d) {
        amount = a;
        category = c;
        date = d;
    }

    public String toString() {
        return amount + " | " + category + " | " + date;
    }
}

public class ExpenseTracker {

    static ArrayList<Expense> list = new ArrayList<>();
    static String file = "expense.dat";

    static void add(double amt, String cat, String dt) {
        list.add(new Expense(amt, cat, LocalDate.parse(dt)));
    }

    static void display() {
        System.out.println("\nAll Expenses:");
        for (Expense e : list)
            System.out.println(e);
    }

    static void monthlyReport(int month) {
        double total = 0;

        System.out.println("\nMonthly Report:");
        for (Expense e : list) {
            if (e.date.getMonthValue() == month) {
                System.out.println(e);
                total += e.amount;
            }
        }

        System.out.println("Total Expense = ₹" + total);
    }

    static void highestCategory() {
        HashMap<String, Double> map = new HashMap<>();

        for (Expense e : list)
            map.put(e.category,
                    map.getOrDefault(e.category, 0.0) + e.amount);

        String maxCat = "";
        double max = 0;

        for (String k : map.keySet()) {
            if (map.get(k) > max) {
                max = map.get(k);
                maxCat = k;
            }
        }

        System.out.println("\nHighest Category: "
                + maxCat + " = ₹" + max);
    }

    static void save() {
        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(file));

            out.writeObject(list);
            out.close();

            System.out.println("\nData Saved!");
        } catch (Exception e) {
            System.out.println("Save Error");
        }
    }

    static void load() {
        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(file));

            list = (ArrayList<Expense>) in.readObject();
            in.close();

            System.out.println("Previous Data Loaded!");
        } catch (Exception e) {
            System.out.println("No Old Data Found");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        load();

        System.out.print("Enter number of expenses: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nExpense " + i);

            System.out.print("Amount: ");
            double amt = sc.nextDouble();
            sc.nextLine();

            System.out.print("Category: ");
            String cat = sc.nextLine();

            System.out.print("Date (YYYY-MM-DD): ");
            String dt = sc.nextLine();

            add(amt, cat, dt);
        }

        display();

        System.out.print("\nEnter month number: ");
        int m = sc.nextInt();

        monthlyReport(m);

        highestCategory();

        save();

        sc.close();
    }
}