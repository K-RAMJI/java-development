class Demo4 {

    int x;
    static int counter = 0;

    static void display(Demo4 obj_ref){

        System.out.println("Object "+ ++counter +": "+obj_ref.x);
    }

    static void main(String[] args) {
        Demo4 d1 = new Demo4();
        Demo4 d2 = new Demo4();

        d1.x = 100;
        d2.x = 200;

        display(d1);
        display(d2);

    }

}
