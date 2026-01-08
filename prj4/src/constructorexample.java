public class constructorexample{

    int a,b;

    constructorexample(int a, int b){
        this.a=a;
        this.b=b;
    }
    public static void main(String[] args){
        constructorexample obj1=new constructorexample( a: 2, b: 3);
        int d=obj1.add();
        System.out.println(d);
        int e=obj1.multiply();
        System.out.println(e);
    }

    public int add(){
      int c=a+b;
        return c;
    }

    public int multiply(){
      int c=a*b;
        return c;
    }

}
