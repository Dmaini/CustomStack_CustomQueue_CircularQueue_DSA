public class Stackmain {
    public static void main(String[] args) throws Exception {
        //CustomStack stack= new CustomStack(5);
        //stack.push(1);
        //stack.push(2);
        //stack.push(3);
        //stack.push(4);
        //stack.push(5);

        //System.out.println(stack.pop());
        //stack.display();
        //System.out.println(stack.peek());
        //stack.display();
        //stack.length();

        //DynamicStack overcome the problem of getting the array full as it automatically creates new array
        DynamicStack stack= new DynamicStack(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
       // stack.push(6);
        stack.display();
    }
}