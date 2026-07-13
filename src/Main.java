

public class Main {

    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(5);
        
        // Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek());

        // Remove the top element
        System.out.println("Popped: " + stack.pop());

        // Look at the new top
        System.out.println("Top element: " + stack.peek());

        // Check if the stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());


        GenericArrayStack<Integer> numbers =
         new GenericArrayStack<>(5);
         
         numbers.push(10);
         numbers.push(20);

         System.out.println(numbers.pop());


    }




         

    
    

}
