class Demo2 {
    int x;

    void display(){
        System.out.println("x: "+this.x);
    }

    static void main(String[] args) {
        Demo2 d1 = new Demo2();
        Demo2 d2 = new Demo2();

        d1.x = 100;
        d2.x = 200;

        d1.display();
        d2.display();;

    }
}
