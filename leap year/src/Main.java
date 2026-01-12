public class Main {
    public static void main(String[] args) {

        int year = 2001;

        if (year % 4 == 0) {
            System.out.println("leap year");

        } else {

            if (year % 100 == 0) {
                System.out.println("leap year");

            } else {

                if (year % 400 == 0) {
                    System.out.println("leap year");

                } else {

                    System.out.println("year not leap year");
                }

            }
        }
    }
}

