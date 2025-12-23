public class Main {

    public static double f(double x)
    {
        return Math.pow(x, 2); // f(x) = x^2
    }

    public static double calculateSlope(double b)
    {
        double h = 0.00001;
        return (f(b + h) - f(b)) / h;
    }

    public static void main(String[] args)
    {
        System.out.println("Tangent Slope Values from b = -6 to 6:");

        System.out.printf("%-5s | %-12s | %-10s\n", "b", "Point (x,y)", "Slope (m)");


        for (double b = -6; b <= 6; b++) {
            double y = f(b);
            double m = calculateSlope(b);

            System.out.printf("%-5.1f | (%.1f, %.1f) | %.2f\n", b, b, y, m);
        }
    }
}
