import model.Users;
import repository.UserDetailRepo;
import service.ExpenseMaintainService;
import util.ExpenseReciever;
import util.MontlybudgetReciever;
import util.UserDetailReciver;

public class Main {
    public static void main(String[] args) {

        UserDetailReciver userDetailReciver = new UserDetailReciver();
        Users user = userDetailReciver.getUserDetail();      // GET USER ID AND NAME
        UserDetailRepo.collectUserInfo(user);

        MontlybudgetReciever montlybudgetReciever = new MontlybudgetReciever();
        montlybudgetReciever.getMonthlyBudget();          // GET MONTHLY BUDJET TO USER

        ExpenseReciever expenseReciever = new ExpenseReciever();
        expenseReciever.getExpenses();                    // GET EXPENSE OF USER


        ExpenseMaintainService totalExpense =new ExpenseMaintainService();     // GET THE TOTAL EXPENSE OF USER
        totalExpense.getTotalAmountSpend();
        totalExpense.updateBudget();

        UserDetailRepo.display();



    }
}