class practice {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            while(true) {
                System.out.println("Daemon running");
            }
        });

        t.setDaemon(true);
        t.start();

        System.out.println("Main completed");
    }
}