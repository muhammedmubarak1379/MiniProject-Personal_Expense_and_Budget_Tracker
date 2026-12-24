package repository;

import model.Expense;

import java.util.ArrayList;

public class ExpenseRepo {
   public static ArrayList<Expense>expense = new ArrayList<>();
   public static void collectExpense(Expense data){
       expense.add(data);
   }

   }


