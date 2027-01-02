class Demo10{
    int x;
    void compare(Demo10 other)
    {
        System.out.println(this.x);
        System.out.println(other.x);
    }
    static void inspect(Demo10 other)
    {
        System.out.println(other.x);
    }
    static void main(String[] args) {
        Demo10 d1 = new Demo10();
        Demo10 d2 = new Demo10();

        d1.x = 10;
        d2.x = 20;

        d1.compare(d2);
        d2.compare(d1);

        Demo10 caller = null;

        caller.inspect(d2);

    }
}
/*
Questions:

1. In the first compare() invocation, what does this represent?

   'this' refers to the same object that is referenced by d1.
   This is because d1 is the reference used to invoke the instance method.
   When an instance method is invoked, the JVM makes the reference to the
   target object implicitly available inside the method through 'this'.


2. What does other represent?

   'other' refers to the same object that is referenced by d2.
   The reference stored in d2 is explicitly passed as an argument and
   received by the parameter 'other'.


3. In the second invocation, do their meanings change?

   Yes.

   In the first invocation (d1.compare(d2)):
   - 'this' refers to the object referenced by d1.
   - 'other' refers to the object referenced by d2.

   In the second invocation (d2.compare(d1)):
   - 'this' refers to the object referenced by d2.
   - 'other' refers to the object referenced by d1.

   Therefore, the reference represented by 'this' depends on the
   object on which the instance method is invoked, whereas 'other'
   depends on the reference explicitly passed as an argument.


4. In the static method, what does other represent?

   'other' refers to the same object that is referenced by d2.
   The reference stored in d2 is explicitly passed as an argument
   when the static method is invoked and received by the parameter
   'other'.

   Since 'other' is an object reference, we can use it to access
   the instance variables of that object, even though the method
   itself is static.


5. Why does caller.inspect(d2) work even though caller contains null?

   'inspect()' is a static method.

   A static method does not require an object to be invoked.
   Although we are using the reference variable 'caller' to invoke
   the static method, its value (null) is not used as a target
   object for the method invocation.

   Java identifies 'inspect()' as a static method belonging to
   the class Demo10 and invokes it without requiring an object.

   The reference to d2 is explicitly passed as an argument and
   received by the parameter 'other'.

   Therefore, no NullPointerException occurs.

   Note: Invoking a static method using an object reference is
   permitted but not recommended. The recommended approach is
   to invoke it using the class name.


6. What would happen if you replaced caller.inspect(d2) with
   caller.compare(d2)?

   It would throw a NullPointerException at runtime.

   This is because compare() is an instance method and requires
   an actual object on which it can be invoked.

   Since caller contains null, there is no actual target object
   for the instance method invocation.

   Therefore, Java cannot execute the instance method on caller.


The final question:

Why can Java provide 'this' in compare() but not in inspect(),
even though both methods have access to an object reference?

For instance methods, when an instance method is invoked on an
object, the reference to that target object is implicitly made
available inside the method through 'this'.

'this' represents the current object on which the instance
method is invoked.

Therefore, an instance method can directly access the instance
variables belonging to that particular object using 'this'
or even without explicitly writing 'this'.

Whereas, a static method is a class-level method and does not
have an implicitly supplied current-object reference.

Even if a static method is invoked using an object reference,
that reference does not become an implicit current-object
reference inside the static method.

Therefore, 'this' cannot be used inside a static method.

However, a static method can receive object references explicitly
through parameters or obtain references by creating objects.

Using these explicitly available references, a static method
can access and modify the instance variables of the corresponding
objects.

The important distinction is:

- Instance methods receive an implicit reference to the target
  object, which is accessible through 'this'.

- Static methods do not receive an implicit reference to a
  target object. They must use explicitly available object
  references when they need to access instance members.
*/