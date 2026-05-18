public class User {
    private String userName;

    private String password;

    private String fullname;

    private String conatact;

    public User(String userName, String password, String fullname, String conatact) {
        this.userName = userName;
        this.password = password;
        this.fullname = fullname;
        this.conatact = conatact;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getConatact() {
        return conatact;
    }

    public void setConatact(String conatact) {
        this.conatact = conatact;
    }

    @Override
    public String toString() {
        return fullname + "("+userName+")";
    }
}
