package se.Mojujo;

public class Main {
    public static void main(String[] args) {
        int day = 3;
        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday" ;
            default -> "Unknown";
        };

        System.out.println(result);

        Test test = new Test("Freaky");
        System.out.println(test.name());

    }
}