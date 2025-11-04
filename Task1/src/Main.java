 public static void main(String[] args) {
        double a = 17;
        double b = 25;
        double c = 0.3;

        double numerator = Math.pow(a, 2) * c + Math.exp(-c) * Math.cos(b * c);
        double denominator = b * c - Math.exp(-c) * Math.sin(b * c) + 1;
        double x = numerator / denominator;

        double y = Math.exp(2 * c) * Math.log(a + c) - Math.pow(b, 3 * c) * Math.log(b - c);

        System.out.println("a = " + a + ", b = " + b + ", c = " + c);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
