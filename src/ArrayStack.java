
public class ArrayStack {

    //integer version

    private int[] data;
    private int top;    
    
    
    public ArrayStack(int capacity) {
    data = new int[capacity];
    top = -1;
    }


    public void push(int item) {
    
        if (top == data.length - 1){
           System.out.println("Stack Overflow");
           throw new IllegalStateException("Stack is full"); 
        }
       
        top ++;

        data[top] = item;


    }

    public int pop() {

        if(top == -1){
            throw new IllegalStateException("Stack is empty");

        }

        //A void method returns nothing.
        //Since pop() returns the removed element, its return type should be int.
        

        int item = data[top];

        top--;

        return item;
        
    }


    public int peek() {

        if(top == -1){
            throw new IllegalStateException("Stack is empty");

        }

        return data[top];

    }

    public boolean isEmpty(){
        return top == -1;
    }

}
 


 