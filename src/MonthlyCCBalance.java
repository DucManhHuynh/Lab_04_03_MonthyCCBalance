public class MonthlyCCBalance {
    public static void main(String[] args) {
        double cardBalance = 5000.0;
        double interestRate = 0.17;

        double interestMonth1 = cardBalance * interestRate;
        cardBalance = cardBalance + interestMonth1;
        double interestMonth2 = cardBalance * interestRate;

        System.out.println("Interest due after one month is: $" + interestMonth1);
        System.out.println("Interest due after two months is: $" + interestMonth2);
    }
}
