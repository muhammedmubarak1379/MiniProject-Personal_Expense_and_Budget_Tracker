package model;

public class MonthlyBudget {
    double food;
    double transport;
    double utilities;
    double entertainment;
    double other;

    @Override
    public String toString() {
        return "MonthlyBudget{" +
                "food=" + food +
                ", transport=" + transport +
                ", utilities=" + utilities +
                ", entertainment=" + entertainment +
                ", other=" + other +
                '}';
    }

    public MonthlyBudget(double food, double transport, double utilities, double entertainment, double other){
       this.food=food;
       this.transport=transport;
       this.utilities=utilities;
       this.entertainment=entertainment;
       this.other=other;
    }
}
