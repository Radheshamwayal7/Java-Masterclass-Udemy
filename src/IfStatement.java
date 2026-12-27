public class IfStatement {
    public static void main(String[] args) {
        System.out.println("Hii");

        boolean isAlien = true;
        if (isAlien == false) {
            System.out.println("It is Not A Alien!");
            System.out.println("I am Not Scared Of Alien.");
        }

        int myValue = 50;
        if (myValue == 50)
            System.out.print("It Gives AN Error.");

        boolean isCar = false;
        if (isCar == true)
            System.out.print("Small Potato!");

        String car = "Volkswagon";
        boolean isDomestic = car == "Volkswagon" ? false : true ;

        if (isDomestic) {
            System.out.println("isDomestic");
        }

        String s = (isDomestic) ? "This care Is Domestic" : "Not Domestic";
        System.out.println(s);
    }
}
