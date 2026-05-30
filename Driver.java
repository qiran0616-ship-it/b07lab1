public class Driver {
    public static void main(String [] args) {
        Polynomial p = new Polynomial();
        System.out.println(p.evaluate(3));
        double [] c1 = {6,0,0,5};
        Polynomial p1 = new Polynomial(c1);
        double [] c2 = {0,-2,0,0,-9};
        Polynomial p2 = new Polynomial(c2);
        Polynomial s = p1.add(p2);
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        if(s.hasRoot(1))
            System.out.println("1 is a root of s");
        else
            System.out.println("1 is not a root of s");
        double[] c1 = {2, 3};
            int[] e1 = {1, 2};
            Polynomial p2 = new Polynomial(c1, e1);
            
            double[] c2 = {4, 5};
            int[] e2 = {1, 3};
            Polynomial p3 = new Polynomial(c2, e2);
            
            Polynomial product = p2.multiply(p3);
            product.saveToFile("product.txt");
            Polynomial sum = p2.add(p3);
            sum.saveToFile("sum.txt");
            echo "// test" >> Polynomial.java
    }
}
