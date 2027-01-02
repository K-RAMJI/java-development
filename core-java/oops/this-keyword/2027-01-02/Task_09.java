class Demo9
{
    int x;

    static void update(Demo9 obj){
        obj.x = 500;
    }
    static void main(String[] args) {
        Demo9 d1 = new Demo9();
        Demo9 d2 = new Demo9();

        d1.x = 100;
        d2.x = 200;

        update(d2);

        System.out.println(d1.x);
        System.out.println(d2.x);


    }
}

/*
Questions:

1. Why did d1.x remain unchanged?

   The reference value stored in d1 was not passed to the update()
   method. Therefore, the method did not have access to the object
   referenced by d1.

   As a result, d1.x remained unchanged.


2. Why did d2.x change?

   The reference value stored in d2 was passed as an argument to
   the update() method.

   Java passes arguments by value. In this case, the value of the
   reference stored in d2 is copied into the parameter obj.

   Both d2 and obj now refer to the same object.

   Therefore, when we execute obj.x = 500 inside update(), we
   modify the instance variable of that shared object.

   The change is visible through d2 as well.


3. Does the static method need to become an instance method to
   modify an object's instance variable?

   No.

   A static method can access and modify an object's instance
   variables using an explicitly available object reference.

   In this example, the reference is received through the
   parameter obj.

   However, the reference value must be provided to the method
   if we want to modify a particular object's instance variables.
*/