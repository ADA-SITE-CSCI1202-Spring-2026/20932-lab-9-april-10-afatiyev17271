public class GenericNumeric<T extends Number> {

    private T value;

    public GenericNumeric(T value) {
        this.value = value;
    }

    public double reciprocal() {
        return 1.0 / value.doubleValue();
    }

    public double fractionalPart() {
        return value.doubleValue() - Math.floor(value.doubleValue());
    }

    public static boolean isAbsEqual(Number a, Number b) {
        return Math.abs(a.doubleValue()) == Math.abs(b.doubleValue());
    }

    public static void main(String[] args) {
        GenericNumeric<Double> num = new GenericNumeric<>(9.76);

        System.out.println("Reciprocal: " + num.reciprocal());
        System.out.println("Fractional Part: " + num.fractionalPart());

        System.out.println("Abs Equal (5.0, -5.0): " +
                GenericNumeric.isAbsEqual(5.0, -5.0));
    }
}