public class UserDetails {

    private String uName;
    private int uId;
    private  String uEmail;
    private int uPhone;
    private int uAccBalance;

    public UserDetails(String uName, int uAccBalance, int uPhone, String uEmail, int uId) {
        this.uName = uName;
        this.uAccBalance = uAccBalance;
        this.uPhone = uPhone;
        this.uEmail = uEmail;
        this.uId = uId;
    }

    public UserDetails() {
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public int getuPhone() {
        return uPhone;
    }

    public void setuPhone(int uPhone) {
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
