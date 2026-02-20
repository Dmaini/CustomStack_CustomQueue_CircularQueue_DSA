public class CustomStack {
    protected int[] data;
    private static final int Default_Size=10;

    public CustomStack(int size) {
        this.data=new int[size];
    }

    public CustomStack() {
        this(Default_Size);
    }

    private int pointer= -1;

    public boolean push(int item){
        if (isfull()){
            System.out.println("stack is full");
            return false;
        }
        pointer++;
        data[pointer]=item;
        return true;
    }
    public int pop() throws Exception {
        if (isempty()){
            throw new Exception("can not pop from an empty list");
        }
        int removed= data[pointer];
        pointer--;
        return removed;
    }

    public int peek() throws Exception {
        if (isempty()){
            throw new Exception("peek value does not exist because the stack is empty ");
        }
        return data[pointer];
    }
    public void display(){
        for (int i = 0; i < pointer; i++) {
            System.out.print(data[i]+"<-");
        }
        System.out.print("END");
    }

    public void length(){
        int count=0;
        for (int i = 0; i < data.length; i++) {
            count+=1;
        }
        System.out.println(count);
    }


    public boolean isfull() {
        return pointer== data.length-1;
    }
    public boolean isempty(){
        return pointer==-1;
    }


}
