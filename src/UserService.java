import java.util.HashMap;
import java.util.Map;

public class UserService {

    private Map<String,User> userMap = new HashMap<>();

    private User CurrentUser = null;

    boolean registerUser(String username, String password, String fullname, String contact){
        if (userMap.containsKey(username)){
            System.out.println("User alredy taken, Please chose another ");
            return false;
        }
        User user = new User(username, password, fullname,contact);
        userMap.put(username, user);
        System.out.println("Registration successful! ");
        return true;
    }
    boolean loginUser(String username, String password){
        if (!userMap.containsKey(username)){
            System.out.println("No user found with this user");
            return false;
        }
        User user = userMap.get(username);
        if (!user.getPassword().equals(password)){
            System.out.println("Incorrect password ");
            return false;
        }
        CurrentUser= user;
        System.out.println("Welcome : "+ CurrentUser.getFullname()+ "!");
        return true;
    }
    public void LongOutUser(){
        if (CurrentUser !=null){
            System.out.println("Logged out "+CurrentUser.getFullname());
        }
        CurrentUser = null;
    }
    public User GetCurrentUser (){
        return CurrentUser;
    }
    public boolean isLoggenIn(){
        return CurrentUser !=null;
    }
}
