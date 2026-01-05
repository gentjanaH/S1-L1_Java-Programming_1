public class es3 {

    public static double perimetroRettangolo(double b, double h) {
        double sum = b + h;
        return sum * 2;
    }

    public static int pariDispari(int numIntero) {
        if (numIntero % 2 == 0) {
            return 0;
        } else {
            return 1;
        }

    }

    public static double perimetroTriangolo(double A, double B, double C) {

        return A + B + C;

    }

    public static double areaTriangolo(double A, double B, double C) {
        double semiPerimetro = (A + B + C) / 2;
        return Math.sqrt(semiPerimetro * (semiPerimetro - A) * (semiPerimetro - B) * (semiPerimetro - C));
    }

    public static void main(String[] args) {
        System.out.println(perimetroRettangolo(8.5, 5.5));

        System.out.println(pariDispari(100));

        System.out.println("perimetro:" + perimetroTriangolo(3, 4, 5));

        System.out.println("area:" + areaTriangolo(+3, 4, 5));

    }
}
