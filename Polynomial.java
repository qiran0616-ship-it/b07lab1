public class Polynomial{

    private double[] coefficients;
    private int[] exponents;

    public Polynomial(){
        coefficients = new double[]{0};
        exponents = new int[]{0};
    }

    public Polynomial(double[] c, int[] e){
        coefficients = c;
        exponents = e;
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
            sum += coefficients[i] * Math.pow(x,exponents[i]);
        }

        return sum;
    }

    public boolean hasRoot(double x) {
        return evaluate(x)==0;
    }

    public Polynomial multiply(Polynomial y){
        double[] newc = new double[200]{0};
        int[] newe = new int[200]{0};
        for(int i;i<=100;i++){
            for(int j;j<=100;j++){
                newc[i+j] = newc[i+j] + coefficients[i] * y.coefficients[j];
                newe[i+j] = exponents[i] + y.exponents[j];
            }
        }
        return Polynomial(newc, newe);
    }

    public Polynomial(File file) throws IOException {
        String content = new String(java.nio.file.Files.readAllBytes(file.toPath()));
        content = content.trim();
        String[] terms = content.split("(?=[+-])");
        
        java.util.ArrayList<Double> coeffList = new java.util.ArrayList<>();
        java.util.ArrayList<Integer> expList = new java.util.ArrayList<>();
        
        for (String term : terms) {
            if (term.contains("x")) {
                String[] parts = term.split("x");
                double coeff;
                if (parts[0].isEmpty() || parts[0].equals("+")) {
                    coeff = 1;
                } else if (parts[0].equals("-")) {
                    coeff = -1;
                } else {
                    coeff = Double.parseDouble(parts[0]);
                }
                
                int exp;
                if (parts.length > 1 && !parts[1].isEmpty()) {
                    exp = Integer.parseInt(parts[1]);
                } else {
                    exp = 1;
                }
                
                coeffList.add(coeff);
                expList.add(exp);
            } else {
                coeffList.add(Double.parseDouble(term));
                expList.add(0);
            }
        }
    }

    public void saveToFile(String File){

        Scanner scanner = new Scanner(File);
        String line = scanner.nextline();
        scanner.close();

    }

    public void saveToFile(String filename) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < coefficients.length; i++) {
            if (i > 0 && coefficients[i] > 0) {
                sb.append("+");
            }
            sb.append(coefficients[i]);
            if (exponents[i] > 0) {
                sb.append("x");
                if (exponents[i] > 1) {
                    sb.append(exponents[i]);
                }
            }
        }
        java.nio.file.Files.write(java.nio.file.Paths.get(filename), sb.toString().getBytes());
    }

}
