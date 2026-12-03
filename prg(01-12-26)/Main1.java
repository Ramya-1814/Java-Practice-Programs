public class Main1 {
    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bo;
    String st;

    public void print(){
        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(bo);
        System.out.println(st);
    }

    public static void main(String[] args){
        Main1 m = new Main1();
        m.print();
    }
}
