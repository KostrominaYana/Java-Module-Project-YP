import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //new comment
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в \"24 часа Ле-Мана\"!");

        ArrayList<Car> carsList = new ArrayList<>();

        int totalCars = 3;
        for (int i = 1; i <= totalCars; i++) {

            String name;
            while (true) {
                System.out.println("Введите название (марку) автомобиля №" + i + ":");
                name = scanner.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                } else {
                    System.out.println("Название не может быть пустым. Попробуйте ещё раз.");
                }
            }

            int speed;
            while (true) {
                System.out.println("Введите скорость автомобиля (от 1 до 250):");
                String line = scanner.nextLine().trim();

                if (line.isEmpty()) {
                    System.out.println("Значение не может быть пустым. Попробуйте ещё раз.");
                    continue;
                }
                if (!line.matches("\\d+")) {
                    System.out.println("Данные некорректны. Попробуйте ещё раз.");
                    continue;
                }
                speed = Integer.parseInt(line);
                if (speed > 0 && speed <= 250) {
                    break;
                }
                System.out.println("Скорость должна быть от 1 до 250. Повторите попытку.");
            }

            carsList.add(new Car(name,speed));
            System.out.println(String.format("Автомобиль № %d (%s, скорость %d) внесен.", i, name, speed));
        }

        String leader = Race.goRace(carsList);
        System.out.println("Самая быстрая машина: " + leader);

        scanner.close();
    }
}
