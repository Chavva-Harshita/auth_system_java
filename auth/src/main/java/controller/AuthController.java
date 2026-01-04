package controller;

import service.AuthService;
import java.util.Scanner;

public class AuthController {

    public static void run() {

        AuthService authService = new AuthService();
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice == 1) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            boolean registered = authService.register(name, email, password);
            System.out.println(registered
                    ? "Registration successful 🎉"
                    : "User already exists ❌");

        } else if (choice == 2) {
            System.out.print("Enter email: ");
            String email = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            boolean login = authService.login(email, password);
            System.out.println(login
                    ? "Login successful 🔓"
                    : "Invalid credentials ❌");
        } else {
            System.out.println("Invalid choice 🚫");
        }

        sc.close();
    }
}
