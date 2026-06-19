package com.food.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.food.entity.Order;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Online Food Ordering System =====");
            System.out.println("1. Place Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Order Status");
            System.out.println("4. Cancel Order");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            Session session = factory.openSession();
            Transaction tx = session.beginTransaction();

            switch (choice) {

            case 1:

                System.out.print("Order ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Customer Name: ");
                String customer = sc.nextLine();

                System.out.print("Food Item: ");
                String food = sc.nextLine();

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                System.out.print("Total Amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();

                System.out.print("Order Date: ");
                String date = sc.nextLine();

                System.out.print("Order Status: ");
                String status = sc.nextLine();

                Order order = new Order(id, customer, food,
                        qty, amount, date, status);

                session.save(order);
                tx.commit();

                System.out.println("Order Placed Successfully!");
                break;

            case 2:

                List<Order> orders =
                        session.createQuery("from Order", Order.class).list();

                for (Order o : orders) {

                    System.out.println(
                            o.getOrderId() + " | " +
                            o.getCustomerName() + " | " +
                            o.getFoodItem() + " | " +
                            o.getQuantity() + " | " +
                            o.getTotalAmount() + " | " +
                            o.getOrderDate() + " | " +
                            o.getOrderStatus());
                }
                break;

            case 3:

                System.out.print("Enter Order ID: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                Order updateOrder =
                        session.get(Order.class, updateId);

                if (updateOrder != null) {

                    System.out.print("Enter New Status: ");
                    updateOrder.setOrderStatus(sc.nextLine());

                    session.update(updateOrder);
                    tx.commit();

                    System.out.println("Order Updated Successfully!");
                } else {
                    System.out.println("Order Not Found!");
                }
                break;

            case 4:

                System.out.print("Enter Order ID to Cancel: ");
                int deleteId = sc.nextInt();

                Order deleteOrder =
                        session.get(Order.class, deleteId);

                if (deleteOrder != null) {

                    session.delete(deleteOrder);
                    tx.commit();

                    System.out.println("Order Cancelled Successfully!");
                } else {
                    System.out.println("Order Not Found!");
                }
                break;

            case 5:
                session.close();
                factory.close();
                sc.close();
                System.exit(0);

            default:
                System.out.println("Invalid Choice!");
            }

            session.close();
        }
    }
}