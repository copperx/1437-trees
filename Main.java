public class Main {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        bt.insertR(12);
        bt.insertR(5);
        bt.insertR(18);
        bt.insertR(2);
        bt.insertR(9);
        bt.insertR(15);
        bt.insertR(20);
        bt.insertR(17);

        System.out.println(bt.contains(20)); // T
        System.out.println(bt.contains(5)); // T
        System.out.println(bt.contains(50)); // F

    }
}