class Demo5 {
    static void show()
    {
        System.out.println("Static method executed");
    }

    static void main(String[] args) {
        Demo5.show();
        Demo5 d1 = new Demo5();
        d1.show();

        Demo5 d2 = new Demo5();
        d2.show();
    }
}
