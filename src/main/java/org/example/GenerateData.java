package org.example;

import com.github.javafaker.Faker;
import java.util.Locale;

public class GenerateData {
    private static final Faker faker = new Faker(new Locale("eu"));

    // Статические методы - можно вызывать без создания объекта
    public static String getEmail() {
        return faker.internet().emailAddress();
    }

    public static String getPassword() {
        return faker.internet().password();
    }

    public static String getName() {
        return faker.name().firstName();
    }
}