## Operators in java 
 > Operators are special symbols that perform specific operations on one, two, or three operands, and then return a result. In Java, operators are used to manipulate variables and values.
 > Symbols that represent computations like addition, subtraction, multiplication, and division are called operators. The values that the operators act upon are called operands. For example, in the expression `3 + 4`, `3` and `4` are operands, and `+` is the operator.
 >Symbols that tells the compiler to perform sum Operations on operands are called operators. The values that the operators act upon are called operands. For example, in the expression `3 + 4`, `3` and `4` are operands, and `+` is the operator.
 > Symbols that tells the compiler to perform sum Operations 
 
# type of operators in java
1. Arithmetic Operators ( +, -, *, /, % ) binary and unary operators
2. Relational Operators ( ==, !=, <, >, <=, >= )
3. Logical Operators ( &&, ||, ! )
4. Bitwise Operators ( &, |, ^, ~, <<, >>, >>> )
# Arithmetic Operators
> Arithmetic operators are used to perform basic mathematical operations.
 example: 
 ```java    
 sum = a + b; // here + is operator and a,b are operands
 ```
 multiplication example:
 ```java    
 product = a * b; // here * is operator and a,b are operands
 ```
 division example:
 ```java
    quotient = a / b; // here / is operator and a,b are operands
 ```    
 subtraction example:
 ```java
    difference = a - b; // here - is operator and a,b are operands
 ```
# Relational Operators
> Relational operators are used to compare two values. They return a boolean value (true or
    false) based on the comparison.
    example:
    ```java
        if (a == b) { // here == is operator and a,b are operands
            // code to execute if a is equal to b
        }
    ```
    greater than example:
    ```java
        if (a > b) { // here > is operator and a,b are operands
            // code to execute if a is greater than b
        }
    ```
    less than example:
    ```java
        if (a < b) { // here < is operator and a,b are operands
            // code to execute if a is less than b
        }
    ```
# Logical Operators
> Logical operators are used to combine multiple boolean expressions and return a boolean value based on the logical    

    operation performed.
    example:
    ```java
        if (a > b && c < d) { // here && is operator and a,b,c,d are operands
            // code to execute if both conditions are true
        }
    ```
    logical OR example:
    ```java
        if (a > b || c < d) { // here || is operator and a,b,c,d are operands
            // code to execute if at least one condition is true
        }
    ```
    logical NOT example:
    ```java
        if (!(a > b)) { // here ! is operator and a,b are operands
            // code to execute if a is not greater than b
        }
    ```
# Bitwise Operators
> Bitwise operators are used to perform operations on individual bits of integer values. They operate on
    the binary representation of the operands.
        example:
        ```java
            int result = a & b; // here & is operator and a,b are operands
        ```
        bitwise OR example:
        ```java
            int result = a | b; // here | is operator and a,b are operands
        ```
        bitwise XOR example:
        ```java
            int result = a ^ b; // here ^ is operator and a,b are operands
        ```
        bitwise NOT example:
        ```java
            int result = ~a; // here ~ is operator and a is operand
        ```
# Interview Questions
> 1. What are operators in Java?
> 2. What are the types of operators in Java?   
> 3. What is the difference between unary and binary operators in Java?
> 4. Can you give an example of an arithmetic operator in Java?
> 5. How do relational operators work in Java?
> 6. What is the purpose of logical operators in Java?
> 7. How do bitwise operators work in Java?
> 8. Can you explain the difference between logical AND (&&) and bitwise AND (&) operators in Java?
> 9. What is the difference between logical OR (||) and bitwise OR (|) operators in Java?
> 10. How does the logical NOT (!) operator work in Java?
> 11. Can you provide an example of using relational operators in a conditional statement in Java?
> 12. What is the difference between the equality operator (==) and the assignment operator (=) in Java?
> 13. What is the difference between the increment (++) and decrement (--) operators in Java?
> 14. How do the shift operators (<<, >>, >>>) work in Java?
> 15. Can you explain the use of the ternary operator (?:) in Java?