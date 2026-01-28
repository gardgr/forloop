import java.util.Scanner;
        public class Main {

            public static void main(String[] args) {
                int number = 5;
                int sum = 0;

                System.out.println("Gangetabell for tallet " + number);
                System.out.println("----------------------");

                for (int i = 1; i <= 100; i++){
                    int result = number * i;
                    System.out.println(number + " x " + i + " = " + result);
                    sum += result;
                }
                System.out.println("------------------------");
                System.out.println("Summen av tallene er: " + sum);

            }
        }
