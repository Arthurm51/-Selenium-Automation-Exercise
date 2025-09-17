package pages.data;

public class LoginData {
    public static String existingEmail = "testearthurmachadoqa@gmail.com";
    public static String password = "Arthur@123";
    public static String firstName = "Arthur";
    public static String lastName = "Machado";
    public static String fullName = String.format("%s %s", firstName, lastName).trim();
    public static String loggedMessage = "Logged in as";
    public static String emailOrPassIncorrect = "Your email or password is incorrect!";
}
