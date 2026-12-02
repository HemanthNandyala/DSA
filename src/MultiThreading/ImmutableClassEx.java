package MultiThreading;

import java.util.ArrayList;
import java.util.List;

public final class ImmutableClassEx {

    private final int variable1;
    private final int  variable2;
    private final List<Integer> list1;
    public  ImmutableClassEx(int variable1, int variable2, List<Integer> list1)
    {
        this.variable1=variable1;
        this.variable2=variable2;
        this.list1= (list1 == null) ? new ArrayList<>() : new ArrayList<>(list1);
    }


    public int getVariable1()
    {
       return variable1;
    }
    public int getVariable2() {
        return variable2;
    }

    public List<Integer> getList()
    {
        return new ArrayList<>(list1);
    }
    public static void main(String[] args)
    {

    }
}
