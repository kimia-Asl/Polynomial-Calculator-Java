package poly;


public class Main {
    public static void main(String[] args) {
        Polynomial p1 = new Polynomial("3x^5 + 2x - 5");
        Polynomial p2 = new Polynomial("x^2 - 4x + 1");

        System.out.println("P1: " + p1);
        System.out.println("P2: " + p2);

        Polynomial sum = p1.add(p2);
        System.out.println("Sum: " + sum);

        Polynomial diff = p1.subtract(p2);
        System.out.println("Difference: " + diff);

        Polynomial product = p1.multiply(p2);
        System.out.println("Product: " + product);

        Polynomial quotient = p1.divide(p2);
        
        System.out.println("Quotient: " + quotient); 
    }
}
