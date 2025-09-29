package com.pluralsight;

import java.util.Scanner;

public class AstrologyChart {

    private static final String[] ZODIAC_SIGNS = {
            "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
            "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Astrology Chart Generator ===");

        // Prompt for birth info
        System.out.print("Enter birth year (e.g., 1990): ");
        int year = scanner.nextInt();
        System.out.print("Enter birth month (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Enter birth day (1-31): ");
        int day = scanner.nextInt();
        System.out.print("Enter birth hour (0-23): ");
        int hour = scanner.nextInt();
        System.out.print("Enter birth minute (0-59): ");
        int minute = scanner.nextInt();

        // Calculate simplified Sun, Moon, Rising signs
        String sunSign = calculateSunSign(month, day);
        String moonSign = calculateMoonSign(day, month); // simplified
        String risingSign = calculateRisingSign(hour);   // simplified

        System.out.println("\n=== Your Astrology Chart ===");
        System.out.println("Sun:    " + sunSign);
        System.out.println("Moon:   " + moonSign);
        System.out.println("Rising: " + risingSign);

        System.out.println("\n=== Zodiac Wheel ===");
        drawRadialZodiac(sunSign, moonSign, risingSign);

        scanner.close();
    }

    // Simplified Sun sign calculation
    private static String calculateSunSign(int month, int day) {
        switch (month) {
            case 1: return (day <= 19) ? "Capricorn" : "Aquarius";
            case 2: return (day <= 18) ? "Aquarius" : "Pisces";
            case 3: return (day <= 20) ? "Pisces" : "Aries";
            case 4: return (day <= 19) ? "Aries" : "Taurus";
            case 5: return (day <= 20) ? "Taurus" : "Gemini";
            case 6: return (day <= 20) ? "Gemini" : "Cancer";
            case 7: return (day <= 22) ? "Cancer" : "Leo";
            case 8: return (day <= 22) ? "Leo" : "Virgo";
            case 9: return (day <= 22) ? "Virgo" : "Libra";
            case 10: return (day <= 22) ? "Libra" : "Scorpio";
            case 11: return (day <= 21) ? "Scorpio" : "Sagittarius";
            case 12: return (day <= 21) ? "Sagittarius" : "Capricorn";
            default: return "Unknown";
        }
    }

    // Simplified Moon sign calculation (just rotates based on day)
    private static String calculateMoonSign(int day, int month) {
        int index = (day + month - 2) % 12;
        return ZODIAC_SIGNS[index];
    }

    // Simplified Rising sign calculation (rotates by birth hour)
    private static String calculateRisingSign(int hour) {
        int index = (hour / 2) % 12; // every 2 hours = 1 sign
        return ZODIAC_SIGNS[index];
    }

    // Draw ASCII radial zodiac wheel
    private static void drawRadialZodiac(String sun, String moon, String rising) {
        // Radial approximation: 3 rows of 4 signs
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                int idx = i * 4 + j;
                String sign = ZODIAC_SIGNS[idx];

                String marker = " ";
                if (sign.equals(sun)) marker = "S";
                if (sign.equals(moon)) marker = "M";
                if (sign.equals(rising)) marker = "R";
                if (sign.equals(sun) && sign.equals(moon)) marker = "SM";
                if (sign.equals(sun) && sign.equals(rising)) marker = "SR";
                if (sign.equals(moon) && sign.equals(rising)) marker = "MR";
                if (sign.equals(sun) && sign.equals(moon) && sign.equals(rising)) marker = "SMR";

                System.out.printf("[%s%-6s] ", marker, sign);
            }
            System.out.println();
        }
        System.out.println("\nLegend: S=Sun, M=Moon, R=Rising");
    }
}

