class StaticTypingDemo {
    public static void main(String[] args) {
        int number = 10;
        double price = 99.99;
        String message = "Java is statically typed.";

        System.out.println("Number  : " + number);
        System.out.println("Price   : " + price);
        System.out.println("Message : " + message);

        // The following line would produce a compile-time error:
        // number = "ten";
    }
}
