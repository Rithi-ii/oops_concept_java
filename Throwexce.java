public class Throwexce {

    static void vote(int age) {
        if (age < 18) {
            throw new ArithmeticException("Not eligible");
        }
        System.out.println("Eligible for voting");
    }

    public static void main(String[] args) {
        int age = 15;

        try {
            vote(age);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}