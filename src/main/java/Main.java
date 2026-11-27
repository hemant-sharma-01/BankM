import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UdetailFilling udetailFilling = new UdetailFilling();

        Scanner scanner = new Scanner(System.in);
        for (int i = -1; i <0 ; i--) {
            udetailFilling.setUserDetails();
            System.out.println(" ");
            System.out.println("enter -1 if u want to continue");
            i=scanner.nextInt();
        }


    }
}
