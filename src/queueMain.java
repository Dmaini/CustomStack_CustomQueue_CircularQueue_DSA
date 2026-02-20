public class queueMain {
    public static void main(String[] args) throws Exception {
        customQueue stack= new customQueue(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        //stack.push(56);
        //stack.push(100);

        System.out.println(stack.pop());
        stack.display();
        System.out.println();
        System.out.println(stack.pop());
        System.out.println();
        System.out.println(stack.peek());
        stack.display();
    }
}
