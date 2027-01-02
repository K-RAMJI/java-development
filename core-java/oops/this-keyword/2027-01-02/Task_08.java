class Demo8{
    static void staticDisplay(){
        System.out.println("staticDisplay method invoked");
    }

    void instanceDisplay(){

        System.out.println("instanceDisplay method invoked");

    }

    static void main(String[] args) {
        Demo8 d1 = null;
        d1.staticDisplay();
        d1.instanceDisplay();
    }
}