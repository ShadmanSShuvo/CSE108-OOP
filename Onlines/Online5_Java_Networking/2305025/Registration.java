
import java.io.Serializable;



public class Registration implements Serializable{
    private String username;
    private String password;

    public Registration(String username, String password ) {
        this.password = password;
        this.username = username;
    }



    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getpassword() {
        return password;
    }

    public void setpassword(String password) {
        this.password = password;
    }


}

