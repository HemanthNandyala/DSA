package DiamondProblem;

public class ClassC implements ClassA,ClassB{
    public void methold1()
    {
        System.out.println("Diamond problem solved");
    }
    @Override
    public int cost()
    {
        return 400;
    }

        static int methodS()
    {
        return 2000;
    }

    static void main() {
        ClassC c = new ClassC();
        c.methold1();
        System.out.println(c.cost());
        System.out.println(ClassA.methodS());
        System.out.println(ClassC.methodS());
    }
}
