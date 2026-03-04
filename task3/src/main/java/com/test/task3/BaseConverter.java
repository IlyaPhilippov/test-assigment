package com.test.task3;

import java.util.Scanner;

public class BaseConverter {

    public double convert(double celsius, String targetScale){
        return switch (targetScale) {
            case "Кельвины" -> celsiusToKelvin(celsius);
            case "Фаренгейты" -> celsiusToFahrenheit(celsius);
            default -> throw new IllegalArgumentException("Unsupported scale " + targetScale);
        };
    }

    public double celsiusToKelvin(double celsius){
        return celsius + 273.15;
    }

    public double celsiusToFahrenheit(double celsius){
        return celsius * 1.8 + 32;
    }

    public static void main(String[] args) {
        BaseConverter converter = new BaseConverter();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter the temperature in Celsius: ");
        double celsius = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Please enter the target scale: ");
        String targetScale = scanner.nextLine();

        double result = converter.convert(celsius, targetScale);
        System.out.println("The result is: " + result);
    }

}
