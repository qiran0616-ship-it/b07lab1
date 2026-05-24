public class Polynomial{

    private double[] coefficients;

    public Polynomial(){
        coefficients = new double[]{0};
    }

    public Polynomial(double[] c){
        coefficients = c;
    }

    public Polynomial add(Polynomial p){
        int maxlength = 0;

        if(p.coefficients.length >= coefficients.length){
            maxlength = p.coefficients.length; 
        }
        else{
            maxlength = coefficients.length;
        }

        double[] result = new double[maxlength];

        for(int i=0; i<maxlength; i++) {
            double m=0;
            double n=0;
            if(i<coefficients.length)
                m=coefficients[i];
            if(i<p.coefficients.length)
                n=p.coefficients[i];
            result[i]=m+n;
        }

        return new Polynomial(result);
    }

    public double evaluate(double x){
        double sum=0;

        for(int i=0; i<coefficients.length; i++) {
            sum += coefficients[i] * Math.pow(x,i);
        }

        return sum;
    }

    public boolean hasRoot(double x) {
        return evaluate(x)==0;
    }
}
