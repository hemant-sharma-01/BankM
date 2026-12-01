import java.util.ArrayList;

public class UserDetails {

    private String uName;
    private int uId;
    private  String uEmail;
    private long uPhone;
    private int uAccBalance;

    public UserDetails(String uName, int uAccBalance, long uPhone, String uEmail, int uId) {
        this.uName = uName;
        this.uAccBalance = uAccBalance;
        this.uPhone = uPhone;
        this.uEmail = uEmail;
        this.uId = uId;
    }

   private ArrayList<Integer> deposites = new ArrayList<>();
   private ArrayList<Integer> withdrawls = new ArrayList<>();
    public UserDetails() {
    }


    public ArrayList<Integer> getDeposites(){

        return deposites;
    }
    public ArrayList<Integer> getWithdrawls(){

        return  withdrawls;
    }
    public void setDeposites(int amounnt){
        deposites.add(amounnt);
    }
    public  void setWithdrawls(int wammount){
        withdrawls.add(wammount);
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public long getuPhone() {
        return uPhone;
    }

    public void setuPhone(long uPhone) {
        this.uPhone = uPhone;
    }

    public int getuId() {
        return uId;
    }

    public void setuId(int uId) {
        this.uId = uId;
    }

    public String getuEmail() {
        return uEmail;
    }

    public void setuEmail(String uEmail) {
        this.uEmail = uEmail;
    }

    public int getuAccBalance() {
        return uAccBalance;
    }

    @Override
    public String toString() {
        return "UserDetails{" +
                "uName='" + uName + '\'' +
                ", uId=" + uId +
                ", uEmail='" + uEmail + '\'' +
                ", uPhone=" + uPhone +
                ", uAccBalance=" + uAccBalance +
                '}';
    }

    public void setuAccBalance(int uAccBalance) {
        this.uAccBalance = uAccBalance;


    }
}
