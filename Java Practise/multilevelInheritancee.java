class A
{
    void m1(){
        System.out.println("Method m1");
    }
    void m2(){
        System.out.println("Method m2");
    }
}
class B extends A
{
    void m3(){
        System.out.println("Method m3");
    }
    void m4(){
        
        System.out.println("Method m4");
    }
}
class C extends B
{
    void m5(){
        System.out.println("Method m5");
    }
    void m6(){
        System.out.println("Method m6");
    }
}
class multilevelInheritancee
{
    public static void main(String[]args)
    {
        C c=new C();
        c.m1();
        c.m2();
        c.m3();
        c.m4();
        c.m5();
        c.m6();

    }
}