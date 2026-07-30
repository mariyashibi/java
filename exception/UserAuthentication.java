public class UserAuthentication {

    static void check(String username, String password) 
            throws MyException {

        if (!username.equals("admin") || !password.equals("1234")) {
            throw new MyException("Invalid username or password");
        } else {
            System.out.println("Login Successful");
        }
    }

    
}
