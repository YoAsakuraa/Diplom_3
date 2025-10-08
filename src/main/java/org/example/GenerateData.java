package org.example;

import com.github.javafaker.Faker;
import java.util.Locale;

public class GenerateData {
    public static final Faker faker = new Faker(new Locale("eu"));
    private static int emailCounter = 0;

    // Статические методы - можно вызывать без создания объекта
    public static String getEmail() {
        emailCounter++;
        String baseEmail = faker.internet().emailAddress();
        String localPart = baseEmail.split("@")[0];
        String domain = baseEmail.split("@")[1];

        return localPart + "_" + System.currentTimeMillis() + "_" + emailCounter + "@" + domain;
    }

    public static String getPassword() {
        return faker.internet().password(8, 16, true, true, true);
    }

    public static String getName() {
        return faker.name().firstName();
    }



    public static String generateUniqueBodyCreatedUser() {

        String email = faker.internet().emailAddress();
        String password = faker.internet().password();
        String name = faker.name().firstName();

        return String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}",
                email, password, name);
    }
}