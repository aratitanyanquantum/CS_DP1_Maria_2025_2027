
class Stack{

    private int top;
    private int arrayStack[];

    Stack(int top){
        this.top = top;
        this.arrayStack = new int[10];
    }
    public boolean isFull(){
        return (arrayStack.length == top);
    }

    public boolean isEmpty(){
        return(top == -1);
    }

    public void push(int x){
        if(isFull()){
            int [] temp = arrayStack;
            arrayStack = new int[20];
            arrayStack = temp;
        }
        top++;
        arrayStack[top] = x;
    }

    public int pop(){
        if(isEmpty()) return -1;
        top --;
        return arrayStack[top + 1];
    }

    public int peak(){
        return (arrayStack[top]);
    }

    public static void print(int []a){
        for(int i = 0; i < a.length; ++i){
            System.out.println(a[i] + " ");
        }
    }
    public static void main(String args[]){

        Stack s = new Stack(-1);
        s.push(6); s.push(7);  
        print(s.arrayStack);
        //System.out.println(s.pop());

    }
    

}

