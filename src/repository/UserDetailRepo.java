package repository;

import model.Users;

import java.util.ArrayList;

public class UserDetailRepo {
    public static ArrayList<Users>userDetails=new ArrayList<>();
    public static void collectUserInfo(Users users){
        userDetails.add(users);
    }
    public static Users getUserById(int userId){
        for(Users user: userDetails){
            if(user.userId==userId){
                return user;
            }
        }return null;
    }
    public static void display(){
        System.out.println(userDetails);
    }
}
