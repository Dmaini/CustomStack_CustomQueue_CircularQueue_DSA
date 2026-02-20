public class Dynamicqueue extends customQueue {
    public Dynamicqueue() {
        super();
    }

    public Dynamicqueue(int size) {
        super(size);
    }

    //this is the dynamic queue which help us to overcome from the problem of full array

    @Override
    public boolean push(int item){
        if (this.isfull()){
            int[] temp= new int[data.length*2];
            //as the new array being created we need to copy the previous elements into the new created array
            //so for this we need to run the for loop to copy the items
            for (int i = 0; i < data.length-1; i++) {
                temp[i]=data[i];
            }
            data=temp;
        }
        return super.push(item);
    }
}
