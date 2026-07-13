

public class GenericArrayStack<E>{
    
    private E[] data;
    private int top;

    public GenericArrayStack(int capacity){
        /*Java doesn't allow creating arrays of a generic type directly., hence the 
        the 'data' variable will created differently.
        */

        data = (E[]) new Object[capacity];
        // Basically, "Treat Object as an array of E"
        top=-1;
    }
        
        
        
    public void push(E item) {
    
        if (top == data.length - 1){
           System.out.println("Stack Overflow");
           throw new IllegalStateException("Stack is full"); 
        }
       
        top ++;

        data[top] = item;


    }

    public E pop() {

        if(top == -1){
            throw new IllegalStateException("Stack is empty");

        }

        //A void method returns nothing.
        //Since pop() returns the removed element, its return type should be int.
        

        E item = data[top];

        top--;

        return item;
        
    }


    public E peek() {

        if(top == -1){
            throw new IllegalStateException("Stack is empty");

        }

        return data[top];

    }

    public boolean isEmpty(){
        return top == -1;
    }






    
}

