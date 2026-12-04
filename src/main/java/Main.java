import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в \"24 часа Ле-Мана\"");

        ArrayList<Car> carsList = new ArrayList<>();

        int totalCars = 3;
        for (int i = 1; i <= totalCars; i++) {

            System.out.println("Введите название (марку) автомобиля №" + i + ":");
            String name = scanner.next();

            int speed; //тут изначально запуталась с циклом, пыталась через или || зайти и использовать isEmpty, но Алиса Ai посоветовала сделать так и через while
            while (true) {
                System.out.println("Введите скорость автомобиля (от 0 до 250):");
                if (scanner.hasNextInt()) {
                    speed = scanner.nextInt();
                    if (speed > 0 && speed <= 250) {
                        break;
                    }
                    System.out.println("Скорость должна быть от 0 до 250. Повторите попытку.");
                } else {
                    System.out.println("Данные некорректны. Введите ещё раз.");
                    scanner.next();
                }
            }

            carsList.add(new Car(name,speed));
            System.out.println(String.format("Автомобиль №" + i + " (%s, скорость %s) внесен.", name, speed));
        }

        String leader = Race.goRace(carsList); //здесь правильно связать помогла Алиса Ai
        System.out.println("Самая быстрая машина: " + leader);

        scanner.close();
    }
}