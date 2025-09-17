package pages.data;
import utils.DataGenerator;


public class RegisterData {


    public static String firstName = "Arthur";
    public static String lastName = "Machado";
    public static String fullName = String.format("%s %s", firstName, lastName).trim();
    public static String email = DataGenerator.generateRandomEmail();
    public static String genderTitle = "Mr.";
    public static String password = "Arthur@123";
    public static class Birthday {
        public static String day = "27";
        public static String month = "September";
        public static String year = "2001";
    }
    public static Boolean newsletter = Boolean.TRUE;
    public static Boolean specialOffers = Boolean.FALSE;
    public static String company = "LinkedIn";
    public static String firstAddress = "Rua Goioen";
    public static String secondAddress = "Cidade Nova";
    public static String country = "United States";
    public static String state = "Rio Grande do Sul";
    public static String city = "Passo Fundo";
    public static String zipCode = "99022-006";
    public static String mobileNumber = "+55 (54) 99933-5048";
    public static String emailAlreadyExtistMessage = "Email Address already exist!";









}
