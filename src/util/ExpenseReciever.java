package util;

import EnumClasses.Months;
import model.Expense;
import EnumClasses.ExpenseCategories;
import model.Users;
import repository.UserDetailRepo;

import java.time.LocalDate;
import java.util.Scanner;

public class ExpenseReciever {
    Scanner sc =new Scanner(System.in);

    public void getExpenses() {
        System.out.println("UserId : ");
        int userId = sc.nextInt();
        Users user = UserDetailRepo.getUserById(userId);
        if (user == null) {
            System.out.println("User not found");
            return;
        }
         String answer;
        do{
            System.out.println("Enter the amount you spend ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter the categories ");
            String input = sc.nextLine().toUpperCase().trim();
            ExpenseCategories categories = ExpenseCategories.valueOf(input);

            System.out.println("Enter month eg(FEB,MAR) : ");
            String input1=sc.nextLine().toUpperCase().trim();
            Months months=Months.valueOf(input1);

            Expense spend = new Expense(amount, categories, months);

            user.expenses.add(spend);
            System.out.println("do you want to add more expense (yes/no) : ");
            answer=sc.nextLine().trim().toLowerCase();
        }
        while(answer.equalsIgnoreCase("yes"));
        System.out.println("All expenses has been added ");


        }

    }

