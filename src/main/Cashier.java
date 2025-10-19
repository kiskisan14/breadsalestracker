package main;

import config.*;
import java.util.*;

public class Cashier {

    public static void viewProducts(config db) {
        String Query = "SELECT * FROM tbl_bread";
        String[] headers = {"ID", "Product Name", "Type", "Price", "Stock Quantity", "Expiration Date", "Status"};
        String[] columns = {"b_id", "b_name", "b_type", "price", "stock_quantity", "exp_date", "status"};
        db.viewRecords(Query, headers, columns);
    }

    // ✅ FIX: Remove args parameter
    public static void cashierMenu() {
        Scanner sc = new Scanner(System.in);
        config db = new config();

        db.connectDB();
        String resp;
        int action;

        do {
            System.out.println("-- CASHIER MENU --");
            System.out.println("+-----------------------+");
            System.out.println("|  1. Add Product      |");
            System.out.println("|  2. Update Product   |");
            System.out.println("|  3. View Product     |");
            System.out.println("|  4. Delete Product   |");
            System.out.println("|  5. Process Sale     |");
            System.out.println("|  6. View Sales       |");
            System.out.println("+-----------------------+");
            System.out.print("Enter Action: ");
            action = sc.nextInt();

            switch (action) {
                case 1:
                    System.out.print("Enter Bread Name: ");
                    String bname = sc.next();
                    System.out.print("Enter Bread Type: ");
                    String btype = sc.next();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    System.out.print("Enter Expiration Date (YYYY-MM-DD): ");
                    String expdate = sc.next();
                    System.out.print("Status: ");
                    String sts = sc.next();

                    String sql = "INSERT INTO tbl_bread (b_name, b_type, price, stock_quantity, exp_date, status) VALUES (?, ?, ?, ?, ?, ?)";
                    db.addRecord(sql, bname, btype, price, quantity, expdate, sts);
                    break;

                case 2:
                    viewProducts(db);
                    System.out.print("Enter ID to Update: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    bname = sc.next();
                    System.out.print("Enter New Bread Type: ");
                    btype = sc.next();
                    System.out.print("Enter New Price: ");
                    price = sc.nextDouble();
                    System.out.print("Enter New Quantity: ");
                    quantity = sc.nextInt();
                    System.out.print("Enter New Exp. Date (YYYY-MM-DD): ");
                    expdate = sc.next();
                    System.out.print("Enter New Status: ");
                    sts = sc.next();

                    String qry = "UPDATE tbl_bread SET b_name = ?, b_type = ?, price = ?, stock_quantity = ?, exp_date = ?, status = ? WHERE b_id = ?";
                    db.updateRecord(qry, bname, btype, price, quantity, expdate, sts, id);

                    viewProducts(db);
                    break;

                case 3:
                    viewProducts(db);
                    break;

                case 4:
                    viewProducts(db);
                    System.out.print("Enter ID to Delete: ");
                    id = sc.nextInt();

                    qry = "DELETE FROM tbl_bread WHERE b_id = ?";
                    db.deleteRecord(qry, id);

                    viewProducts(db);
                    break;

                case 5:
                    break;
            }

            System.out.print("Continue in Cashier Menu? (y/n): ");
            resp = sc.next();
        } while (resp.equalsIgnoreCase("y"));
        System.out.println("Exiting Cashier Menu...");
    }
}
