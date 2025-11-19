import java.util.regex.Pattern;

public class Login {
    private String username;
    private String password;
    private String cellNumber;
    private String firstName;
    private String lastName;

    public Login() {}

    public Login(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public boolean checkUserName(String username) {
        if (username == null) return false;
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        if (password == null) return false;
        boolean length = password.length() >= 8;
        boolean capital = Pattern.compile(".*[A-Z].*").matcher(password).matches();
        boolean number = Pattern.compile(".*[0-9].*").matcher(password).matches();
        boolean special = Pattern.compile(".*[!@#$%^&*(),.?\":{}|<>].*").matcher(password).matches();
        return length && capital && number && special;
    }

    public boolean checkCellPhoneNumber(String cellNumber) {
        if (cellNumber == null) return false;
        // South African international format +27 followed by 9 digits
        return cellNumber.matches("^\\+27\\d{9}$");
    }

    public String registerUser(String firstName, String lastName, String username, String password, String cellNumber) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        } else if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        } else if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        } else {
            this.firstName = firstName;
            this.lastName = lastName;
            this.username = username;
            this.password = password;
            this.cellNumber = cellNumber;
            return "User registered successfully.";
        }
    }

    public boolean loginUser(String username, String password) {
        if (this.username == null || this.password == null) return false;
        return this.username.equals(username) && this.password.equals(password);
    }

    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return String.format("Welcome %s %s, it is great to see you again.", this.firstName, this.lastName);
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // getters for tests
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellNumber() { return cellNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}
