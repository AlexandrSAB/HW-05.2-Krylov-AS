public class Box<F, S, T> {
    private F first;
    private S second;
    private T third;


    public Box(F first, S second, T third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public double calculateSum() {
        double sum = 0;

        if (first instanceof Number) {
            sum += ((Number) first).doubleValue();
        }

        if (second instanceof Number) {
            sum += ((Number) second).doubleValue();
        }

        if (third instanceof Number) {
            sum += ((Number) third).doubleValue();
        }

        return sum;
    }
}

