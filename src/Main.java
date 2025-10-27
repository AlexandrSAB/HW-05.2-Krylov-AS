
public class Main {
    public static void main(String[] args) {

        Box<String, Integer, Float> box1 = new Box<>("ноль", 10, 5.5f);
        Box<Integer, Float, String> box2 = new Box<>(20, 3.14f, "два");
        Box<Float, String, Integer> box3 = new Box<>(2.5f, "четыре", 15);

        double totalSum = box1.calculateSum() + box2.calculateSum() + box3.calculateSum();

        System.out.println("Сумма всех чисел: " + totalSum);
    }
}