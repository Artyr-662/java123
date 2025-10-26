public class Main {
    public static void main(String[] args) {
        // Тестовые данные
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000, "AB1234CD"),
            new Car(2, "Toyota", "Corolla", 2018, "White", 20000, "EF5678GH"),
            new Car(3, "BMW", "X5", 2019, "Blue", 45000, "IJ9012KL"),
            new Car(4, "Toyota", "RAV4", 2021, "Red", 30000, "MN3456OP"),
            new Car(5, "Toyota", "Prius", 2015, "Silver", 15000, "QR7890ST")
        };

        // Тестирование метода getCarByBrend
        System.out.println("=== Тест метода getCarByBrend ===");
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Найдено Toyota: " + toyotaCars.length);
        
        Car[] bmwCars = getCarByBrend(cars, "BMW");
        System.out.println("Найдено BMW: " + bmwCars.length);
        
        Car[] audiCars = getCarByBrend(cars, "Audi");
        System.out.println("Найдено Audi: " + audiCars.length);

        // Тестирование метода getCarByBrendAndYearOperational
        System.out.println("\n=== Тест метода getCarByBrendAndYearOperational ===");
        int currentYear = java.time.Year.now().getValue();
        System.out.println("Текущий год: " + currentYear);
        
        Car[] oldToyotas = getCarByBrendAndYearOperational(cars, "Toyota", 3);
        System.out.println("Toyota старше 3 лет: " + oldToyotas.length);
        
        Car[] veryOldToyotas = getCarByBrendAndYearOperational(cars, "Toyota", 5);
        System.out.println("Toyota старше 5 лет: " + veryOldToyotas.length);
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        
        // Подсчет количества машин нужной марки
        for (Car car : cars) {
            if (car.getBrand().equals(brend)) {
                count++;
            }
        }
        
        // Создание массива результатов
        Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            if (car.getBrand().equals(brend)) {
                result[index++] = car;
            }
        }
        
        return result;
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = java.time.Year.now().getValue();
        int count = 0;
        
        // Подсчет количества машин, удовлетворяющих условиям
        for (Car car : cars) {
            int carAge = currentYear - car.getYear();
            if (car.getBrand().equals(brend) && carAge > years) {
                count++;
            }
        }
        
        // Создание массива результатов
        Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            int carAge = currentYear - car.getYear();
            if (car.getBrand().equals(brend) && carAge > years) {
                result[index++] = car;
            }
        }
        
        return result;
    }
}