## Variables and Data Types in Java
> In Java, variables are used to store data values. Each variable has a specific data type that determines the kind of data it can hold. Java is a statically-typed language, which means that the data type of a variable must be declared before it can be used.

# types of Variables in Java
1. Local Variables: These are declared inside a method, constructor, or block and can only
    be used within that method, constructor, or block. They are created when the method is called and destroyed when the method exits.
2. Instance Variables: These are declared inside a class but outside any method, constructor, or block. They are created when an object of the class is instantiated and destroyed when the object is destroyed. Each object has its own copy of instance variables.
3. Class Variables (Static Variables): These are declared with the `static` keyword inside a
    class but outside any method, constructor, or block. They are shared among all instances of the class and are created when the class is loaded    and destroyed when the class is unloaded.    
4. Parameters: These are variables that are passed to a method or constructor when it is called. They are used to provide input values to the method or constructor and can be of any data type.
5. Constants: These are variables whose values cannot be changed once they are assigned. In Java, constants are declared using the `final` keyword. For example:
```java 
final int MAX_SIZE = 100; // declares a constant named MAX_SIZE
```
## Declaring Variables
> To declare a variable in Java, you need to specify the data type followed by the variable
> name. For example:
```java>
int x; // declares an integer variable named x
``` 
``` java
String name; // declares a String variable named name
```
``` java
double price; // declares a double variable named price
```

