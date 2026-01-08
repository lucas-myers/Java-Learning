package p1;

public class c2 {
    void aMethod(){
        c1 objc1 = new c1();
        //can access c1.x;
        //can access c1.y;
        //cannot access o.z;
        objc1.x=2;
        objc1.y=3;
        objc1.z=3;
        objc1.m1();
        objc1.m2();
        objc1.m3();
       // can invoke c1.m1();
        //can invoke c1.m2();
        //cannot invoke c1.m3();
    }
}
