public class Example {

    public int increase(int value){
        return value * 2;
    }
    public int decrease(int value){
        return value/2;
    }
    public boolean isSame(int value){
        return value == increase(decrease(value));
    }
    public static void main(String[] args) {    
        Example ex = new Example();
        System.out.println(ex.isSame(5));
        System.out.println(ex.isSame(4));
    }
}
