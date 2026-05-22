class Books {
    int number = 10;

    void increment() {
        number = number + 1;
    }

    public static void main(String[] args) {
        Books obj1 = new Books();
        Books obj2 = new Books();
        Books obj3 = new Books();

        obj1.increment();
        obj2.increment();
        obj3.increment();

        System.out.println(obj1.number);
        System.out.println(obj2.number);
        System.out.println(obj3.number);
    }
}
