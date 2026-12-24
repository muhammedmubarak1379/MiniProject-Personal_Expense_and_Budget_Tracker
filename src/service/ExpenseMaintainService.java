package service;

import model.Expense;
import model.MonthlyBudget;
import model.Users;
import repository.UserDetailRepo;

import java.util.Scanner;

public class ExpenseMaintainService {
    Scanner sc =new Scanner(System.in);
    public void getTotalAmountSpend(){
        System.out.println("Enter userId to know amount you spend ");
        int userId = sc.nextInt();
        Users user=UserDetailRepo.getUserById(userId);

        if (user==null){
            System.out.println("User not found");
            return;
        }
        double total=0;
        for(Expense expense: user.expenses){
            total+=expense.getAmount();
        }
        System.out.println("The total Amount you spend :"+total);
    }

    public void updateBudget(){
        System.out.println("to update monthly budget enter your ID :");
        int userId =sc.nextInt();
        Users user=UserDetailRepo.getUserById(userId);
        if (user==null){
            System.out.println("User not found ");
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

    }


    public void expenseBasedOnMonth(){
        System.out.println("Enter the UserId to know the Expense based on month:  ");
        int userId=sc.nextInt();
        Users user=UserDetailRepo.getUserById(userId);
        if(user==null){
            System.out.println("User not found ");
            return;
        }
        System.out.println("Enter the month : ");
        String monthInput=sc.nextLine().trim().toUpperCase();

        for(Expense expense: user.expenses){
            
        }



    }
}
