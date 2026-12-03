
## Sample Final Exam Questions


1. What is the problem with the following code?
    ```java
        public class Pet
        {
            public void eatFood(String foodItem);
            public void doTrick(String trickName);
            public String toString()
            {
                return "This is a pet!";
            }
        }
    ```
    - Interfaces cannot have methods with a method body (unless they are default or static)


1. Which of the following describes an abstract class?
    - can hold both abstract and concrete methods

1. What is the difference between comparable and comparator?
   - comparable: natural ordering comparator: additional ordering
   
1. How do you create your own exception?
   - extend the Exception class

1. What is the difference between an Error and an Exception?
   - Errors are large, unrecoverable problems, Exceptions can be handled
   
1. True/False: A JFrame is used to hold and organize multiple components directly
   - False

1. True/False: FlowLayout is the default layout manager
   - True

1. Which of the following is most concise way of implementing an ActionListener?
   - lambda expression

1. True/False: The generic data type must always be accompanied by <>
   - False

1. What is wrong with this class header?
    ```java
        public class MovingTruck <E extends Comparable<E>>
    ```
    - nothing is wrong

1. What does this header mean?
    ```java
        public class MovingTruck <E extends Comparable<E>>
    ```
    - MovingTruck can contain any object that implements Comparble

1. What is wrong with the given code?
    ```java
        import java.util.ArrayList;
        import java.util.PriorityQueue;
    
        public class MovingTruck <E extends Comparable<E>> {
            private PriorityQueue<E> movingBoxes = new PriorityQueue<>();
    
            public void addAllBoxes(ArrayList<E> newBoxes) {
                movingBoxes.addAll(newBoxes);
            }   
        }
        class Test {
            public static void main(String[] args) {
                MovingTruck<String> truckContents = new MovingTruck<>();
                ArrayList<Integer> numbers = new ArrayList<>();
                truckContents.addAllBoxes(numbers);
            }
        }
    ```
    - numbers must be an ArrayList of String

1. What might I need to change if I wanted addAllBoxes to work for any class that extends E?
    ```java
        import java.util.ArrayList;
        import java.util.PriorityQueue;
    
        public class MovingTruck <E extends Comparable<E>> {
            private PriorityQueue<E> movingBoxes = new PriorityQueue<>();
    
            public void addAllBoxes(ArrayList<E> newBoxes) {
                movingBoxes.addAll(newBoxes);
            }   
        }
    ```
    - Change ArrayList<E> to ArrayList<? extends E>

1. Assuming the generic method is implemented properly, what is wrong with the following code?
    ```java
        import java.util.*;
    
        class Test {
            public static void main(String[] args) {
                LinkedList<Integer> nums = new LinkedList<>();
                String min = findMin(nums);
            }
            public static <T> T findMin(LinkedList<T> items) {
                // assume method is fully and correctly implemented
            }
        }
    ```
    - type mismatch since T is defined as Integer not String

1. What is the difference between Collections and Collection?
    - Collections: class; Collection: interface

1. Which operation does an ArrayList perform better than a LinkedList?
    - Data Access (get)

1. Which of the following is a correct statement about LinkedLists?
    - they make better use of memory as elements aren't stored contigously

1. True/False: Stack is a class and an ADT in Java
    - True

1. Which of the following describes how a Stack stores/accesses items?
    - LIFO

1. Which of the following is the best example of when to use a standard Queue?
    - To represent a line of customers at the DMV

1. True/False: ADTs specify an exact data type
    - False

1. True/False: ADTs do not specify an exact implementation OR memory usage
    - True

1. True/False: The contents of a PriorityQueue are always sorted
    - False

1. True/False: Sets allow duplicates in Java
    - False

1. True/False: Maps contain two generic data types that the user needs to specify
    - True

1. True/False: Recursion is always the best way to implement a solution to a problem
    - False

1. What is wrong with the following code?
    ```java
        public static int recursiveMethod(int value) {
            value = value - 1;
            int result = recursiveMethod(value);
            return result;
        }
    ```
    - A StackOverflowError will be thrown

1. How could you fix the following code?
    ```java
        public static int recursiveMethod(int value) {
            value = value - 1;
            int result = recursiveMethod(value);
            return result;
        }
    ```
    - Add a base case

1. Assuming WorkerThread is a properly defined class extending Thread, what is wrong with the following code?
    ```java
        public class ThreadMain {
            public static void main(String[] args) {
                Thread t1 = new WorkerThread();
                Thread t2 = new WorkerThread();
    
                t1.run();
                t2.run();
            }
        }   
    ```
    - calling run() directly will not actually create a new execution thread

1. What is the point of calling join()?
    - to cause the thread to pause execution until the joined thread is done

1. What is the point of the Runnable interface?
    - Allows for multithreading even if your class already extends another
    
1. Which of the following is the most valid way to handle race conditions?
    - synchronized methods / volatile variables

1. Which of the following sort algorithms is the fastest?
    - Merge

1. Swing component commonly used as a container object
    - JPanel

1. Swing component representing the window
    - JFrame

1. What kind of copy is being made in this example
    ```java
        public class Container {

            private ArrayList<Item> contents;

            public Container(ArrayList<Item> initial){
                this.contents = initial;
            }
        }
    ```
    - Shallow Copy

1. Since java doesn't have multi-inheritance, we often use _____ instead
    - Interfaces

1. Most concise way to add an ActionListener
    - Lambda Expression

1. What type of copy is being made in this example
    ```java
    public class Container {

        private ArrayList<Item> contents;

        public Container(ArrayList<Item> initial){
            for(Item i : initial){
                this.contents.add(new Item(i));
            }
        }
    }
    ```
    - Deep Copy

1. When adding an ActionListener, use this so action is encapsulated in a separate pre-existing component (i.e. not accessible by a different component)
    - Top Level Class

1. Lets us define data types as a parameters
    - Generics

1. Which of the following is true about type T?
    ```java
    public class Container<T extends Comparable<T>> {

        private ArrayList<T> contents;

        public Container(ArrayList<T> initial){
            this.contents.addAll(initial);
        }
    }

    ```

    - T must implement the comparable against another T

1. Method that was no body
    - Abstract Method

1. Handles an exception when it is thrown
    - Catch Block

1. Denotes that a generic should implement an interface
    - extends

1. Mostly static utility class commonly used with Lists
    - Collections

1. Which of the following will print LAST?
    ```java
        public static void doThing(){
            try {
                System.out.println("One");
                throw new Exception();
            }
            catch (Exception e){
                System.out.println("Two");
                return;
            }
            finally {
                System.out.println("Three");
            }
        }
    ```
    - "Three"

1. What class do we extend when we want to define our own error types?
    - Exception

1. What interface do we use when we want sort our own custom classes in a natural order?
    - Comparable

1. Copies an object's reference
    - Shallow Copy

1. Constructor that takes in an instance of the same object
    - Copy Constructor

1. Indicates that a method will duck its responsibility
    - Throws

1. Lets you specify that a generic should be an instance of a parent type
    - Bounded types


## Recursion Sample Questions:
(mostly from CodingBat)

1. Given a string, compute recursively (no loops) a new string where all the lowercase 'x' chars have been changed to 'y' chars.

```java

changeXY("codex") → "codey"
changeXY("xxhixx") → "yyhiyy"
changeXY("xhixhix") → "yhiyhiy"
```

```java
public String changeXY(String str) {
    // implement me
}
```


2. Given a string, return recursively a "cleaned" string where adjacent chars that are the same have been reduced to a single char. So "yyzzza" yields "yza".

```java
stringClean("yyzzza") → "yza"
stringClean("abbbcdd") → "abcd"
stringClean("Hello") → "Helo"
```

```java
public String stringClean(String str) {
    // implement me
}
```

2. Given an array of ints, is it possible to choose a group of some of the ints, such that the group sums to the given target with this additional constraint: If a value in the array is chosen to be in the group, the value immediately following it in the array must not be chosen. (No loops needed.)
```java
groupNoAdj(0, [2, 5, 10, 4], 12) → true
groupNoAdj(0, [2, 5, 10, 4], 14) → false
groupNoAdj(0, [2, 5, 10, 4], 7) → false
```

```java
public boolean groupNoAdj(int start, int[] nums, int target) {
    // implement me
}
```