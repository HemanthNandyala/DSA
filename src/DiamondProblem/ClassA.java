package DiamondProblem;

public interface ClassA {
    public void methold1();

    default int cost(){
        return 200;
    }
    static int methodS()
    {
        return 1000;
    }
}
