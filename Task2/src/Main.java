import java.util.Scanner;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть a: ");
        double a = scanner.nextDouble();

        System.out.print("Введіть b: ");
        double b = scanner.nextDouble();

        System.out.print("Введіть x: ");
        double x = scanner.nextDouble();

        double fx;

        if (x >= 0 && x < 5) {
            fx = Math.sin(3 * x);
        } else if (x == 5) {
            fx = 2 * Math.exp(a * x - 1) + 1;
        } else if (x > 5 && x <= 12) {
            fx = 1.0 / (b * x - a);
        } else {
            System.out.println("x не входить у допустимий діапазон [0,12]");
            return;
        }
        
        System.out.println("Результат:");
        System.out.println("f(x) = " + fx);
    }
