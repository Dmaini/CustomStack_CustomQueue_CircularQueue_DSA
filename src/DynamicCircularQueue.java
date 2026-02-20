public class DynamicCircularQueue extends CircularQueue {
    public DynamicCircularQueue() {
        super();
    }

    public DynamicCircularQueue(int size) {
        super(size);
    }

    @Override
    public boolean push(int item) {
        if (this.isfull()){
            int[] temp =new int[data.length*2];
            //to copy the data from the previous array into the new one
            for (int i = 0; i < data.length; i++) {
                temp[i]=data[(front+i)% data.length];
            }
            front=0;
            end= data.length;
            data=temp;
        }
        return super.push(item);
    }
}
