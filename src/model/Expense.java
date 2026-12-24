package model;

import EnumClasses.ExpenseCategories;
import EnumClasses.Months;

public class Expense {
    double amount;
    ExpenseCategories categories;
    Months months;

    @Override
    public String toString() {
        return "Expense{" +
                "amount=" + amount +
                ", categories=" + categories +
                ", month=" + months +
                '}';
    }

    public Expense( double amount, ExpenseCategories categories, Months months){
    this.amount=amount;
    this.categories=categories;
    this.months = months;
}



    public double getAmount() {
        return amount;
    }
    public ExpenseCategories categories(){
        return categories;
    }

    public Months getDate() {
        return months;
    }


    public void setAmount(double amount){
    this.amount=amount;
    }

    public void setCategories(ExpenseCategories categories) {
        this.categories = categories;
    }

    public void setDate(Months months) {
        this.months = months;
    }

}