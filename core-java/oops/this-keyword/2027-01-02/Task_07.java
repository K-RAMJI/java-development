class Demo7 {
    int x;
    static void display(Demo7 obj){
        System.out.println(obj.x);
    }
    static void main(String[] args) {
        Demo7 d1 = new Demo7();
        Demo7 d2 = new Demo7();
        d1.x=100;
        d2.x=200;

        d1.display(d2);
        d2.display(d1);


    }
}

/*
Questions:

1. In d1.display(d2), which reference is passed to the parameter obj?

   The reference value stored in d2 is passed as an argument to
   the static method and received by the parameter obj.

   Java passes arguments by value. Therefore, the reference value
   is copied into obj.

   Both d2 and obj refer to the same object.


2. Does d1 become the current object of the static method?

   No.

   display() is a static method. Therefore, it does not have an
   implicitly supplied current-object reference.

   Even though we invoke the static method using d1, d1 does not
   become an implicit reference inside the method.

   Technically, the static method does not have 'this'.


3. What determines the value printed: the reference before the dot
   or the argument inside the parentheses?

   The argument inside the parentheses determines the object
   whose instance variable is accessed.

   In d1.display(d2), the reference value stored in d2 is passed
   to the parameter obj.

   Therefore, obj refers to the same object as d2, and obj.x
   accesses that object's instance variable.

   The reference before the dot (d1) does not determine which
   object's instance variable is accessed.

   Note: Invoking a static method using an object reference is
   permitted but not recommended. The preferred approach is
   Demo7.display(d2).
*/