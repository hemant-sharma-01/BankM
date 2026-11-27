import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class UdetailFilling {


    ArrayList<UserDetails> ud = new ArrayList<>();

    int acc1 = 0;
    int id1 =0;

    public void setUserDetails() {
        System.out.println("choose 1 for signup");
        System.out.println("choose 2 for login");
        System.out.println("choose 3 for fetch all data");
        Scanner scanner = new Scanner(System.in);

        int selectLogin = scanner.nextInt();


        switch (selectLogin) {

            case 1:
                System.out.println("you want signup");
                System.out.println("enter name");
                String name = scanner.next();
                System.out.println("enter phone number");
                int phone= scanner.nextInt();
                System.out.println("enter email id");
                String mail = scanner.next();

                int currentId =++id1;
              UserDetails userDetails= new UserDetails(name,acc1,phone,mail,currentId);
              ud.add(userDetails);
                System.out.println("your id is "+id1);

                break;


            case 2:
                System.out.println("you want login");
                System.out.println("can u please give me your id");
                int giveId = scanner.nextInt();
                for (int i = 0; i < ud.size(); i++) {
                    if(ud.get(i).getuId()==giveId){
                        System.out.println("your acc found");
                        System.out.println("here is your details");

                        System.out.println(ud.get(i).toString());
                        System.out.println("hello "+ud.get(i).getuName()+" "+ " sir");
                        System.out.println("lets begin");
                    }
                }
                break;

            case 3:
                for (int i = 0; i < ud.size(); i++) {
                    System.out.println(ud.get(i).toString());
                }
               break;


            default:
                System.out.println("i think u chose wrong one");

        }




    }
}

