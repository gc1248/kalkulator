public class Obliczenia {

    public double dodawanie(double a, double b) {
        return a + b;
    }

    public double odejmowanie(double a, double b) {
        return a - b;
    }

    public double mnozenie(double a, double b) {
        return a * b;
    }

    public double dzielenie(double a, double b) {
        if(b == 0) {
            throw new ArithmeticException("Nie można dzielić przez 0");
        } else {
            return a / b;
        }
    }

    public double potegowanie(double a, double b) {
        return Math.pow(a, b);
    }
}
