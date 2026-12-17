public class Main3 {
    static int i;
    static public void display(){
        i += 1;
        System.out.println(i);
    }
    static void call(){
        Main3.display();

    }
    public static void main(String[] args){
        Main3 o1 = new Main3();
        Main3 o2 = new Main3();
        Main3.call();
        Main3.display();

        o1.display();
        o2.display();
    }
}
