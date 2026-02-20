public class customQueue {
    //it refers as the first in first out or last in last out
    protected int[] data;
    private static final int Default_Size=10;

    public customQueue() {
        this(Default_Size);
    }
    public customQueue(int size){
        this.data=new int[size];
    }
    private int End=0;

    //if we want to push the item in the array
    public boolean push(int item){
        if (this.isfull()){
            System.out.println("stack is full");
            return false;
        }
        data[End++]=item;
        return true;
    }

    //In here the pop is different from the stack as in this the first inserted will come out first
    public int pop(){
        if(this.isempty()){
            return -1;
        }
        int removed= data[0];
        //now we need to shift the integer 1 step forward as we removed our first item
        for (int i = 1; i < data.length; i++) {
            data[i-1]=data[i];
        }
        End--;
        return removed;
    }
    public int peek() throws Exception {
        if (this.isempty()) {
            throw new Exception("u canot peek from an empty queue");
        }
        return data[0];
    }
    public void display(){
        for (int i = 0; i < End; i++) {
            System.out.print(data[i]+"<-");
        }
        System.out.print("END");
    }

    public boolean isfull() {
        return End== data.length;
    }
    public boolean isempty(){
        return End==0;
    }
}
