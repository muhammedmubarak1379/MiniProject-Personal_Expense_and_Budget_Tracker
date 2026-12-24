package util;

import model.Users;

import java.util.Scanner;

public class UserDetailReciver {
    Scanner sc =new Scanner(System.in);
    public Users getUserDetail(){
        System.out.println("Enter user ID" );
        int userId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your name");
        String userName=sc.nextLine();
         Users user=new Users(userId,userName);
         return user;
    }
}
