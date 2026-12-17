public class Main2 {
    static int i;
    public void display(){
        i += 1;
        System.out.println(i);
    }
    public static void main(String[] args){
        Main2 o1 = new Main2();
        Main2 o2 = new Main2();
        o1.display();
        o2.display();
    }
}
