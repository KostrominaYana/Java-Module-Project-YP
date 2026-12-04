import java.util.ArrayList;

public class Race {
    public static String goRace(ArrayList<Car> carsList) { //с этой строкой помогла Алиса Ai
        String leader = "";
        int time = 24;
        int distance = 0;

        for (int i = 0; i < carsList.size(); i++) {
            Car car = carsList.get(i);
            int newDistance = car.speed * time;
            System.out.println(String.format("Расстояние автомобиля №" + (i + 1) + " (%s): ", car.name) + newDistance);
            if (newDistance > distance) {
                distance = newDistance;
                leader = car.name;
            }
        }
        return leader;
    }
}
