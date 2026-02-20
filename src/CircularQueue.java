public class CircularQueue {
    protected int[] data;
    private static final int Default_Size=10;

    protected int front=0;
    protected int end=0;

    public int size=0;

    public CircularQueue() {
        this(Default_Size);
    }
    public CircularQueue(int size){
        this.data=new int[size];
    }
    //if we want to push the item in the array
    public boolean push(int item){
        if (this.isfull()){
            System.out.println("stack is full");
            return false;
        }
        data[end++]=item;
        end=end% data.length;
        size++;
        return true;
    }

    //In here the pop is different from the stack as in this the first inserted will come out first
    public int pop(){
        if(this.isempty()){
            return -1;
        }
        int removed= data[front++];
        front=front% data.length;
        size--;
        return removed;
    }
    public int peek() throws Exception {
        if (this.isempty()) {
            throw new Exception("u canot peek from an empty queue");
        }
        return data[front];
    }
    public void display(){
        if (this.isempty()){
            System.out.println("empty");
            return;
        }
        int i=front;
        do {
            System.out.print(data[i]+"->");
            i= i % data.length;
            i++;
        }while (i!=end);
        System.out.print("END");
    }

    public boolean isfull() {
        return size== data.length;
    }
    public boolean isempty(){
        return size==0;
    }
}
