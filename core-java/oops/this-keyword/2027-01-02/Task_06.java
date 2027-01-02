class Demo6 {
    int x;
    static void display(Demo6 obj){
        System.out.println(obj.x);
    }
    static void main(String[] args) {
        Demo6 d1 = new Demo6();
        Demo6 d2 = new Demo6();
        d1.x=100;
        d2.x=200;

        display(d1);
        display(d2);


    }
}