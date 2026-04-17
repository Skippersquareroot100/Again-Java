class CommandLineArgsDemo {
    public static void main(String[] args) {
        System.out.println("Number of arguments: " + args.length);

        for (int index = 0; index < args.length; index++) {
            System.out.println("args[" + index + "] = " + args[index]);
        }
    }
}
