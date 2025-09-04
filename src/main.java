import java.util.Scanner;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        UserName user = new UserName();
        user.run();
    }
}

class UserName {
    private Scanner sc = new Scanner(System.in);
    private Calculator calculator = new Calculator();

    public void run() {
        System.out.print("Здравствуйте, введите свое имя: ");
        String name = sc.nextLine();
        System.out.println("Привет, " + name + "!");

        while (true) {
            System.out.print("Введите первое число: ");
            int firstNum = Integer.parseInt(sc.nextLine());

            System.out.print("Выберите операцию 1 - '+', 2 - '-', 3 - '/', 4 - '*', 5 - 'Выход': ");
            int operator = Integer.parseInt(sc.nextLine());

            if (operator == 5) {
                System.out.println("Выход из приложения.");
                break;
            }

            System.out.print("Введите второе число: ");
            int secondNum = Integer.parseInt(sc.nextLine());

            switch (operator) {
                case 1:
                    System.out.println("Результат: " + calculator.add(firstNum, secondNum));
                    break;
                case 2:
                    System.out.println("Результат: " + calculator.minus(firstNum, secondNum));
                    break;
                case 3:
                    if (secondNum == 0) {
                        System.out.println("На 0 делить нельзя!");
                    } else {
                        System.out.println("Результат: " + calculator.divide(firstNum, secondNum));
                    }
                    break;
                case 4:
                    System.out.println("Результат: " + calculator.multiply(firstNum, secondNum));
                    break;
                default:
                    System.out.println("Неверная операция!");
            }
        }
    }
}

class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int minus(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        return a / b;
    }
}
