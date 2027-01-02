class Demo3 {
    int x = 50;

    void display()
    {
        System.out.println(x);
        System.out.println(this.x);
    }

    static void main(String[] args) {
        Demo3 t1 = new Demo3();
        Demo3 t2 = new Demo3();

        t1.display();
        t2.display();
    }

}
