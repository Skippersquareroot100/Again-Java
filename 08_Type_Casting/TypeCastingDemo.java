class TypeCastingDemo {
    public static void main(String[] args) {
        int wholeNumber = 10;
        double widenedValue = wholeNumber; // implicit casting

        double decimalValue = 10.75;
        int narrowedValue = (int) decimalValue; // explicit casting

        System.out.println("Implicit casting:");
        System.out.println("int value     : " + wholeNumber);
        System.out.println("double value  : " + widenedValue);

        System.out.println();
        System.out.println("Explicit casting:");
        System.out.println("double value  : " + decimalValue);
        System.out.println("int value     : " + narrowedValue);
    }
}
