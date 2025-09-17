package utils;

import com.github.javafaker.Faker;

public class DataGenerator {
    private static final Faker faker = new Faker();

    public static String generateRandomEmail() {
        String emailPrefix = faker.name().username(); // ex: arthur.machado123
        return emailPrefix + "@testmail.com";
    }
}