public class Challange1 {
    public static void main(String[] args) {
        double a = 20.00d;
        double b = 80.00d;

        double c = (a + b) * 100.00d;
        System.out.println(c);

        double remainder = c % 40.00d;
        System.out.println(remainder);

        boolean checkRemainder = (remainder == 0) ? true : false;
        System.out.print(checkRemainder);

        if(!checkRemainder) {
            System.out.println("We Got Some Remainder .");
        }
    }
}