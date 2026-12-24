package model;

import java.util.ArrayList;
import java.util.List;

public class Users {
    public int userId;
    String userName;
    public List<Expense> expenses = new ArrayList<>();
    public MonthlyBudget monthlyBudget;

    @Override
    public String toString() {
        return "Users{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", expenses=" + expenses +
                ", monthlyBudget=" + monthlyBudget +
                '}';
    }

    public Users(int userId, String userName, MonthlyBudget monthlyBudget) {
        this.userId = userId;
        this.userName = userName;
        this.monthlyBudget = monthlyBudget;
    }

    public Users(int userId, String userName) {
        this.userId=userId;
        this.userName=userName;
    }
}
