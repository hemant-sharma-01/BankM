import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UdetailFilling {

    int deposite;
    int withdraw;

    Scanner sc1 = new Scanner(System.in);
    ArrayList<UserDetails> ud = new ArrayList<>();
    BankDao bankDao = new BankDao();

    int acc1 = 0;
    int id1 = 0;

    protected int readInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc1.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid whole number.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc1.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    public void setUserDetails() {
        int selectLogin = readInt("choose 1 for signup\nchoose 2 for login\nchoose 3 for fetch all data");

        switch (selectLogin) {

            // 1. SIGNUP
            case 1:
                System.out.println("you want signup");
                System.out.println("enter name");
                String name = sc1.nextLine();

                long phone = readLong("enter phone number");
                System.out.println("enter email id");
                String mail = sc1.nextLine();

                try {
                    int currentId = bankDao.createUser(name, phone, mail, acc1);
                    id1 = currentId;
                    UserDetails userDetails = new UserDetails(name, acc1, phone, mail, currentId);
                    ud.add(userDetails);
                    System.out.println("your id is " + currentId);
                } catch (SQLException e) {
                    System.out.println("Database error during signup: " + e.getMessage());
                }
                break;

            // 2. LOGIN + DEPOSIT & WITHDRAW
            case 2:
                System.out.println("you want login");
                int giveId = readInt("can u please give me your id");

                UserDetails loggedUser = null;
                int uind = -1;

                try {
                    loggedUser = bankDao.getUserById(giveId);
                } catch (SQLException e) {
                    System.out.println("Database error during login: " + e.getMessage());
                    break;
                }

                if (loggedUser != null) {
                    System.out.println("your acc found");
                    System.out.println("here is your details");
                    System.out.println(loggedUser.toString());
                    System.out.println("hello " + loggedUser.getuName() + " sir");
                    System.out.println("lets begin");

                    ud.clear();
                    ud.add(loggedUser);
                    uind = 0;
                }

                if (uind == -1) {
                    System.out.println("Account id not found for id :- " + giveId);
                    break;
                }

                int digit = readInt("what u wanna do\npress 1 for deposite\npress 2 for withdraw");
                switch (digit) {
                    case 1:
                        int amount = readInt("enter the amount u want to deposite");
                        if (amount <= 0) {
                            System.out.println("please enter a positive number");
                        } else {
                            deposite = amount;
                            int accbal1 = ud.get(uind).getuAccBalance();
                            int updatedBal = deposite + accbal1;
                            try {
                                bankDao.updateBalance(ud.get(uind).getuId(), updatedBal);
                                ud.get(uind).setuAccBalance(updatedBal);
                                ud.get(uind).setDeposites(amount);
                                System.out.println("Deposited. New balance: " + updatedBal);
                                bankDao.recordTransaction(ud.get(uind).getuId(), "DEPOSIT", amount);
                            } catch (SQLException e) {
                                System.out.println("Database error during deposite: " + e.getMessage());
                            }
                        }
                        break;

                    case 2:
                        int amount2 = readInt("enter the amount u want to withdraw");
                        int accbal = ud.get(uind).getuAccBalance();
                        if (amount2 <= 0) {
                            System.out.println("enter the positive number");
                        } else if (amount2 > accbal) {
                            System.out.println("influcient balance please enter valid number");
                        } else {
                            withdraw = amount2;
                            int balance1 = accbal - withdraw;
                            try {
                                bankDao.updateBalance(ud.get(uind).getuId(), balance1);
                                ud.get(uind).setuAccBalance(balance1);
                                ud.get(uind).setWithdrawls(amount2);
                                System.out.println("Withdrawn. New balance: " + balance1);
                                bankDao.recordTransaction(ud.get(uind).getuId(), "WITHDRAW", amount2);
                            } catch (SQLException e) {
                                System.out.println("Database error during withdraw: " + e.getMessage());
                            }
                        }
                        break;

                    default:
                        System.out.println("enter a valid number");
                        break;
                }
                break;

            // 3. FETCH ALL DATA
            case 3:
                try {
                    List<UserDetails> dbUsers = bankDao.getAllUsers();
                    if (dbUsers.isEmpty()) {
                        System.out.println("No accounts found yet");
                    } else {
                        for (int i = 0; i < dbUsers.size(); i++) {
                            System.out.println(dbUsers.get(i).toString());
                        }
                    }
                } catch (SQLException e) {
                    System.out.println("Database error fetching users: " + e.getMessage());
                }
                break;

            default:
                System.out.println("i think u chose wrong one");
                break;
        }
    }
}