class RuntimeInfo {
    public static void main(String[] args) {
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Java Vendor : " + System.getProperty("java.vendor"));
        System.out.println("JVM Name    : " + System.getProperty("java.vm.name"));
        System.out.println("OS Name     : " + System.getProperty("os.name"));
    }
}
