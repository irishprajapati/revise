In java we have many types of data types

boolean
string
integer
float
the generics:
int x = 10;
String data = "hello"
int s1 = data // it can be stored as s1 because of data is string
java is a typed language //cant perform unknown operation
Upcasting and downcasting in java:
int a = 10;
long l = a; //long is greater than integer = no problems
long l = 1234957575;
int a1 = (int) l; //this is casting
Upcasting
class Animal{
Animal a = new Dog(); //it can be wrote as this // a = parent class as animal and the dog is the child class
Animal a2 = new Cat() // a2 = parent class and Cat = child class

}
class Dog extends Animal{

}
class Cat extends Animal{

}

Animal = parent class (it will have basic methods) and the child class will have those methods
//error types
compile time and run time exception
compile time = when we cant compile the code
run time = when the run fail because of the error in the code
// compile time errors are better than run time in the production.

//start of generics
when we need different data types we should be making different class
we can make the class generic too
class Data<T>{
T value;

}
//bounds in generics
upper bound
class Data<T extends Number>{

}

when should we use <T> and <?> wildcards in generics
