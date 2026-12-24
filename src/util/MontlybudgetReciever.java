package util;

import model.MonthlyBudget;
import model.Users;
import repository.UserDetailRepo;

import java.util.Scanner;

public class MontlybudgetReciever {
    Scanner sc = new Scanner(System.in);

    public void getMonthlyBudget() {
        System.out.println("User ID ");
        int userId = sc.nextInt();
        Users user = UserDetailRepo.getUserById(userId);
        if (user == null) {
            System.out.println("user not found");
            return;
        }
        System.out.println("enter FOOD Budget");
        double food = sc.nextDouble();

        System.out.println("Enter TRANSPORT Budget");
        double transport = sc.nextDouble();

        System.out.println("Enter UTILITIES Budget");
        double utilities = sc.nextDouble();

        System.out.println("Enter ENTERTAINMENT Budget");
        double entertainment = sc.nextDouble();

        System.out.println("Enter OTHER Budget");
        double other = sc.nextDouble();

        MonthlyBudget budget = new MonthlyBudget(food, transport, utilities, entertainment, other);

        user.monthlyBudget = budget;
        double totalBudget = food + entertainment + utilities + transport + other;
        System.out.println("budget has been assigned your total budget is : " + totalBudget);
    }
}
